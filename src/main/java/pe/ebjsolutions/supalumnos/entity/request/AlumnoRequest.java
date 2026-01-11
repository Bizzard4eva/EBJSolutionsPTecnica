package pe.ebjsolutions.supalumnos.entity.request;

import lombok.*;

import java.time.LocalDate;

@Builder @Getter @Setter
@AllArgsConstructor @NoArgsConstructor
public class AlumnoRequest {

    private Long codigo;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombres;
    private String direccion;
    private LocalDate fechaNacimiento;
}
