package pe.ebjsolutions.supalumnos.mapper;

import pe.ebjsolutions.supalumnos.entity.Alumno;
import pe.ebjsolutions.supalumnos.entity.request.AlumnoRequest;
import pe.ebjsolutions.supalumnos.entity.response.AlumnoResponse;

import java.time.LocalDate;
import java.time.Period;

public class AlumnoMapper {

    public static Alumno toEntity(AlumnoRequest request) {
        return  Alumno.builder()
                .codigo(request.getCodigo())
                .apellidoPaterno(request.getApellidoPaterno())
                .apellidoMaterno(request.getApellidoMaterno())
                .nombres(request.getNombres())
                .direccion(request.getDireccion())
                .fechaNacimiento(request.getFechaNacimiento())
                .build();
    }

    public static AlumnoResponse toResponse(Alumno alumno) {

        var edad = Period.between(alumno.getFechaNacimiento(), LocalDate.now()).getYears();

        return AlumnoResponse.builder()
                .codigo(alumno.getCodigo())
                .apellidoMaterno(alumno.getApellidoMaterno())
                .apellidoPaterno(alumno.getApellidoPaterno())
                .nombres(alumno.getNombres())
                .direccion(alumno.getDireccion())
                .fechaNacimiento(alumno.getFechaNacimiento())
                .edad(edad)
                .build();
    }
}
