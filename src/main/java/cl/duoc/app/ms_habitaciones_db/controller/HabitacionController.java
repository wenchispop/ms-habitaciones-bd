package cl.duoc.app.ms_habitaciones_db.controller;

import cl.duoc.app.ms_habitaciones_db.model.dto.HabitacionDTO;
import cl.duoc.app.ms_habitaciones_db.service.HabitacionService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/habitaciones")
@Slf4j
public class HabitacionController {

    private final HabitacionService habitacionService;

    public HabitacionController(HabitacionService habitacionService) {
        this.habitacionService = habitacionService;
    }

    @GetMapping
    public ResponseEntity<List<HabitacionDTO>> listar() {
        log.info("DB - GET /api/v1/habitaciones");
        return ResponseEntity.ok(habitacionService.listarHabitaciones());
    }

    @PostMapping
    public ResponseEntity<HabitacionDTO> crear(@Valid @RequestBody HabitacionDTO habitacionDTO) {
        log.info("DB - POST /api/v1/habitaciones, datos: {}", habitacionDTO);
        HabitacionDTO creado = habitacionService.crearHabitacion(habitacionDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @GetMapping("/{id}")
    public ResponseEntity<HabitacionDTO> obtenerPorId(@PathVariable Long id) {
        log.info("DB - GET /api/v1/habitaciones/{}", id);
        return ResponseEntity.ok(habitacionService.obtenerHabitacionPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<HabitacionDTO> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody HabitacionDTO habitacionDTO) {
        log.info("DB - PUT /api/v1/habitaciones/{}, datos: {}", id, habitacionDTO);
        habitacionDTO.setId(id);
        HabitacionDTO actualizado = habitacionService.actualizarHabitacion(id, habitacionDTO);
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("DB - DELETE /api/v1/habitaciones/{}", id);
        habitacionService.eliminarHabitacion(id);
        return ResponseEntity.noContent().build();
    }
}

