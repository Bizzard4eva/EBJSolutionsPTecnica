package pe.ebjsolutions.supalumnos.usecases;

import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PathVariable;
import pe.ebjsolutions.supalumnos.entity.Alumno;
import pe.ebjsolutions.supalumnos.entity.request.AlumnoRequest;
import pe.ebjsolutions.supalumnos.entity.response.AlumnoResponse;

import java.util.List;
import java.util.Optional;

@Component
public interface IAlumno {

    List<AlumnoResponse> list();
    AlumnoResponse get(Long codigo);
    AlumnoResponse create(AlumnoRequest alumno);
    AlumnoResponse update(Long codigo, AlumnoRequest alumno);
    void delete(Long codigo);
}
