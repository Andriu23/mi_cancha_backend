package com.micancha.config;

import com.micancha.emuns.EstadoUsuario;
import com.micancha.emuns.TipoRol;
import com.micancha.entity.RolEntity;
import com.micancha.entity.UsuarioEntity;
import com.micancha.repository.RolRepository;
import com.micancha.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
@Profile("dev")
public class DataInitializer implements CommandLineRunner {

    private static final String ADMIN_EMAIL = "admin@admin.com";

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public DataInitializer(UsuarioRepository usuarioRepository, RolRepository rolRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {

        for (TipoRol tipo : TipoRol.values()) {
            if (rolRepository.findByTipo(tipo.name()).isEmpty()) {
                RolEntity rol = new RolEntity();
                rol.setTipo(tipo.name());
                rolRepository.save(rol);
            }
        }

        if (usuarioRepository.findByEmail(ADMIN_EMAIL).isEmpty()) {
            RolEntity rolAdmin = rolRepository.findByTipo(TipoRol.ADMIN.name())
                    .orElseThrow(() -> new IllegalStateException("No existe el rol ADMIN"));

            UsuarioEntity admin = new UsuarioEntity();
            admin.setNombre("Administrador");
            admin.setTelefono("0000000000");
            admin.setEmail(ADMIN_EMAIL);
            admin.setContrasena(passwordEncoder.encode("123admin"));
            admin.setEstado(EstadoUsuario.ACTIVO.name());
            admin.setRol(rolAdmin);
            usuarioRepository.save(admin);
        }
    }
}
