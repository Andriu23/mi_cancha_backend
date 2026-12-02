package com.micancha.service;

import com.micancha.dto.LoginRequestDto;
import com.micancha.dto.LoginResponseDto;
import com.micancha.dto.UsuarioDto;
import com.micancha.dto.UsuarioRequestDto;
import com.micancha.entity.UsuarioEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UsuarioService {
    Page<UsuarioDto> findAll(Pageable pageable);
    UsuarioDto findById (Long id);
    UsuarioDto save(UsuarioRequestDto usuarioRequestDto);
    UsuarioDto update(Long id, UsuarioDto usuarioDto);
    void deleteById(Long id);
    LoginResponseDto login(LoginRequestDto dto);
}

