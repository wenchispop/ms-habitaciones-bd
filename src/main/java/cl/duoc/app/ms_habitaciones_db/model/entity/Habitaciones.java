package cl.duoc.app.ms_habitaciones_db.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "habitacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Habitaciones {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 10)
    private String numero;

    @Column(nullable = false, length = 50)
    private String tipo;

    @Column(name = "precio_por_noche", nullable = false)
    private BigDecimal precioPorNoche;

    private Boolean disponible = true;
}