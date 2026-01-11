package pe.ebjsolutions.supalumnos.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity @Setter @Getter @Builder
@AllArgsConstructor @NoArgsConstructor
public class Alumno {

    @Id
    @Column(length = 10, nullable = false)
    private Long codigo;
    @Column(length = 20, nullable = false)
    private String apellidoPaterno;
    @Column(length = 20, nullable = false)
    private String apellidoMaterno;
    @Column(length = 30, nullable = false)
    private String nombres;
    @Column(length = 60, nullable = false)
    private String direccion;
    @Column(nullable = false)
    private LocalDate fechaNacimiento;
}
