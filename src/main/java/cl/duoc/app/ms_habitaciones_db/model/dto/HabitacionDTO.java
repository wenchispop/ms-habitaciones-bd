package cl.duoc.app.ms_habitaciones_db.model.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class HabitacionDTO {

    private Long id;

    @NotBlank(message = "El número de habitación es obligatorio")
    @Size(min = 1, max = 10, message = "El número debe tener entre 1 y 10 caracteres")
    private String numero;

    @NotBlank(message = "El tipo de habitación es obligatorio")
    @Size(max = 50, message = "El tipo debe tener máximo 50 caracteres")
    private String tipo;

    @NotNull(message = "El precio por noche es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El precio debe ser mayor a 0")
    private BigDecimal precioPorNoche;

    private Boolean disponible;

}