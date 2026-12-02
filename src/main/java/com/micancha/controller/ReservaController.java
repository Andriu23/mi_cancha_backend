package com.micancha.controller;

import com.micancha.repository.ReservaRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaRepository reservaRepository;

    public ReservaController(ReservaRepository reservaRepository) {
        this.reservaRepository = reservaRepository;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    @Transactional(readOnly = true)
    public List<Map<String, Object>> getAll() {

        return reservaRepository.findAll().stream().map(reserva -> {

            Map<String, Object> datos = new HashMap<>();

            datos.put("id", reserva.getId());
            datos.put("usuarioId", reserva.getUsuarioEntity().getId());
            datos.put("fechaCreacion", reserva.getFechaCreacion());
            datos.put("nombreContacto", reserva.getNombreContacto());
            datos.put("telefono", reserva.getTelefono());
            datos.put("jugadores", reserva.getJugadores());
            datos.put("notas", reserva.getNotas());

            return datos;

        }).toList();
    }
}
