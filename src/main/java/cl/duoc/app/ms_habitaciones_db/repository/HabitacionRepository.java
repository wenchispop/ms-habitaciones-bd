package cl.duoc.app.ms_habitaciones_db.repository;

import cl.duoc.app.ms_habitaciones_db.model.entity.Habitaciones;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HabitacionRepository extends JpaRepository<Habitaciones, Long> {
}
