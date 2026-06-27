package cl.duoc.app.ms_habitaciones_db.service;

import cl.duoc.app.ms_habitaciones_db.model.dto.HabitacionDTO;
import cl.duoc.app.ms_habitaciones_db.model.entity.Habitaciones;
import cl.duoc.app.ms_habitaciones_db.repository.HabitacionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@Slf4j
public class HabitacionService {

    private final HabitacionRepository habitacionRepository;

    public HabitacionService(HabitacionRepository habitacionRepository) {
        this.habitacionRepository = habitacionRepository;
    }

    // Listar
    public List<HabitacionDTO> listarHabitaciones() {
        log.info("Listando todas las habitaciones");
        return habitacionRepository.findAll().stream().map(this::convertirADTO).toList();
    }

    // Crear
    public HabitacionDTO crearHabitacion(HabitacionDTO dto) {
        log.info("Creando nueva habitación con número: {}", dto.getNumero());
        Habitaciones habitaciones = convertirAEntidad(dto);
        Habitaciones guardado = habitacionRepository.save(habitaciones);
        log.info("Habitación creada con ID: {}", guardado.getId());
        return convertirADTO(guardado);
    }

    // Obtener por ID
    public HabitacionDTO obtenerHabitacionPorId(Long id) {
        log.info("Buscando habitación con ID: {}", id);
        Habitaciones habitaciones = habitacionRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Habitación no encontrada con ID: " + id));
        return convertirADTO(habitaciones);
    }

    // Actualizar
    public HabitacionDTO actualizarHabitacion(Long id, HabitacionDTO dto) {
        log.info("Actualizando habitación con ID: {}", id);
        Habitaciones habitacionesExistente = habitacionRepository.findById(id).orElseThrow(() -> new NoSuchElementException("Habitación no encontrada con ID: " + id));
        habitacionesExistente.setNumero(dto.getNumero());
        habitacionesExistente.setTipo(dto.getTipo());
        habitacionesExistente.setPrecioPorNoche(dto.getPrecioPorNoche());
        habitacionesExistente.setDisponible(dto.getDisponible());
        Habitaciones actualizado = habitacionRepository.save(habitacionesExistente);
        log.info("Habitación actualizada: {}", actualizado.getId());
        return convertirADTO(actualizado);
    }

    // Eliminar
    public void eliminarHabitacion(Long id) {
        log.info("Eliminando habitación con ID: {}", id);
        if (!habitacionRepository.existsById(id)) {
            throw new NoSuchElementException("Habitación no encontrada con ID: " + id);
        }
        habitacionRepository.deleteById(id);
        log.info("Habitación eliminada con ID: {}", id);
    }

    // Métodos de conversion
    private HabitacionDTO convertirADTO(Habitaciones habitaciones) {
        return new HabitacionDTO(
                habitaciones.getId(),
                habitaciones.getNumero(),
                habitaciones.getTipo(),
                habitaciones.getPrecioPorNoche(),
                habitaciones.getDisponible()
        );
    }

    private Habitaciones convertirAEntidad(HabitacionDTO dto) {
        Habitaciones habitaciones = new Habitaciones();
        habitaciones.setId(dto.getId());
        habitaciones.setNumero(dto.getNumero());
        habitaciones.setTipo(dto.getTipo());
        habitaciones.setPrecioPorNoche(dto.getPrecioPorNoche());
        habitaciones.setDisponible(dto.getDisponible() != null ? dto.getDisponible() : true);
        return habitaciones;
    }
}
