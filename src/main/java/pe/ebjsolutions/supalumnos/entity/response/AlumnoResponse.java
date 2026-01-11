package pe.ebjsolutions.supalumnos.entity.response;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDate;

@Builder @Getter
public class AlumnoResponse {

    private Long codigo;
    private String apellidoPaterno;
    private String apellidoMaterno;
    private String nombres;
    private String direccion;
    private LocalDate fechaNacimiento;
    private Integer edad;
}
