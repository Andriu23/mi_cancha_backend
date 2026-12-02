package com.micancha.controller;

import com.micancha.dto.ReservaDto;
import com.micancha.dto.DetalleReservaDto;
import com.micancha.service.DetalleReservaServiceJPA;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/reservas")
public class DetalleReservaController {

    private final DetalleReservaServiceJPA servicio;

    public DetalleReservaController(DetalleReservaServiceJPA servicio) {
        this.servicio = servicio;
    }

    public record Confirmacion(
            @NotEmpty List<@Valid ReservaDto> horarios,
            @NotBlank String nombre,
            @NotBlank String telefono,
            @NotNull @Min(1) @Max(22) Integer jugadores,
            @Size(max = 1000) String notas
    ) {}

    // Confirmar una reserva
    @PostMapping
    public Map<String, Long> confirmar(
            @Valid @RequestBody Confirmacion datos,
            Principal principal) {

        return Map.of(
                "reservaId",
                servicio.confirmar(datos, principal.getName())
        );
    }

    // Consultar las reservas del usuario autenticado
    @GetMapping("/mias")
    public List<Map<String, Object>> mias(Principal principal) {

        return servicio.mias(principal.getName());
    }

    // Consultar todos los detalles sin paginación
    @GetMapping("/detalles")
    @PreAuthorize("hasRole('ADMIN')")
    public List<DetalleReservaDto> getAll() {

        return servicio.getAll(Pageable.unpaged()).getContent();
    }

    // Actualizar el estado del detalle de una reserva
    @PutMapping("/detalle/{id}/estado")
    public void estado(
            @PathVariable Long id,
            @RequestBody Map<String, String> datos,
            Principal principal) {

        servicio.estado(
                id,
                datos.get("estado"),
                principal.getName()
        );
    }

    // Consultar los horarios ocupados
    @GetMapping("/ocupadas")
    public List<Map<String, Object>> ocupadas() {

        return servicio.ocupadas();
    }
}