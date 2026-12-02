package com.micancha.service;

import com.micancha.dto.LoginRequestDto;
import com.micancha.dto.LoginResponseDto;
import com.micancha.dto.UsuarioDto;
import com.micancha.dto.UsuarioRequestDto;
import com.micancha.emuns.EstadoUsuario;
import com.micancha.emuns.TipoRol;
import com.micancha.entity.RolEntity;
import com.micancha.entity.UsuarioEntity;
import com.micancha.exception.CredencialesInvalidasException;
import com.micancha.exception.DatosInvalidosException;
import com.micancha.exception.UsuarioDuplicadoException;
import com.micancha.exception.UsuarioNoEncontradoException;
import com.micancha.mapper.UsuarioRequestMapper;
import com.micancha.mapper.UsuarioMapper;
import com.micancha.repository.RolRepository;
import com.micancha.repository.UsuarioRepository;
import com.micancha.security.JwtUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
public class UsuarioServiceJPA implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final UsuarioMapper usuarioMapper;
    private final UsuarioRequestMapper usuarioRequestMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;


    public UsuarioServiceJPA(
            UsuarioRepository usuarioRepository,
            UsuarioMapper usuarioMapper,
            RolRepository rolRepository,
            UsuarioRequestMapper usuarioRequestMapper,
            AuthenticationManager authenticationManager,
            JwtUtil jwtUtil,
            PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.usuarioMapper = usuarioMapper;
        this.rolRepository = rolRepository;
        this.usuarioRequestMapper = usuarioRequestMapper;
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;

        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UsuarioDto> findAll(Pageable pageable) {
        return this.usuarioRepository.findAll(pageable)
                .map(usuarioMapper::toDto);
    }

    @Override
    public UsuarioDto findById(Long id) {
        return this.usuarioMapper.toDto(usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNoEncontradoException("Usuario con encontrado con Id " + id)));
    }

    @Override
    @Transactional
    public UsuarioDto save(UsuarioRequestDto dto) {

        if (!dto.contrasena().equals(dto.confirmarContrasena())) {
            throw new DatosInvalidosException("Las contraseñas no coinciden");
        }

        String email = dto.email().trim().toLowerCase();
        String telefono = dto.telefono().replaceAll("\\s+", "");

        if (usuarioRepository.existsByEmailIgnoreCase(email)) {
            throw new UsuarioDuplicadoException("Ya existe un usuario con el correo " + email);
        }
        if (usuarioRepository.existsByTelefono(telefono)) {
            throw new UsuarioDuplicadoException("Ya existe un usuario con el teléfono " + telefono);
        }

        RolEntity rolCliente = rolRepository.findByTipo(TipoRol.CLIENTE.name())
                .orElseThrow(() -> new DatosInvalidosException("No existe el rol " + TipoRol.CLIENTE.name()));

        UsuarioEntity usuario = usuarioRequestMapper.toEntity(dto);
        usuario.setNombre(dto.nombre().trim());
        usuario.setEmail(email);
        usuario.setTelefono(telefono);
        usuario.setContrasena(passwordEncoder.encode(dto.contrasena()));
        usuario.setEstado(EstadoUsuario.ACTIVO.name());
        usuario.setRol(rolCliente);

        return usuarioMapper.toDto(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional
    public UsuarioDto update(Long id, UsuarioDto usuarioDto) {
        return null;
    }

    @Override
    public void deleteById(Long id) {

    }

    @Override
    @Transactional(readOnly = true)
    public LoginResponseDto login(LoginRequestDto dto) {
        String email = dto.email().trim().toLowerCase();

        UserDetails userDetails;
        try {
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(email, dto.contrasena()));
            userDetails = (UserDetails) authentication.getPrincipal();
        } catch (AuthenticationException e) {
            throw new CredencialesInvalidasException("Correo o contraseña incorrectos");
        }

        UsuarioEntity usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new CredencialesInvalidasException("Correo o contraseña incorrectos"));

        String token = jwtUtil.generateToken(userDetails);

        return new LoginResponseDto(token, "Bearer", usuario.getId(),
                usuario.getNombre(), usuario.getEmail(), usuario.getRol().getTipo());
    }
}


