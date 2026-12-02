package com.micancha.controller;

import com.micancha.dto.UsuarioDto;
import com.micancha.dto.UsuarioRequestDto;
import com.micancha.entity.UsuarioEntity;
import com.micancha.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public PagedModel<UsuarioDto> getAll(@PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC)
                                         Pageable pageable) {
        return new PagedModel<>(usuarioService.findAll(pageable));
    }

    @GetMapping("/{id}")
    public UsuarioDto getUsuarioById(@PathVariable Long id) {
        return usuarioService.findById(id);
    }


    @PutMapping("/{id}")
    public UsuarioDto updateUsuario(@PathVariable Long id, @RequestBody UsuarioEntity usuario) {
        return null;
    }


    @DeleteMapping("/{id}")
    public void deleteUsuario(@PathVariable Long id) {
        usuarioService.deleteById(id);
    }
}
