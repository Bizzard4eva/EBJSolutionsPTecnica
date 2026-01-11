package pe.ebjsolutions.supalumnos.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pe.ebjsolutions.supalumnos.entity.Alumno;
import pe.ebjsolutions.supalumnos.entity.request.AlumnoRequest;
import pe.ebjsolutions.supalumnos.entity.response.AlumnoResponse;
import pe.ebjsolutions.supalumnos.exception.AlumnoCantBeCreatedException;
import pe.ebjsolutions.supalumnos.exception.AlumnoNotFoundException;
import pe.ebjsolutions.supalumnos.mapper.AlumnoMapper;
import pe.ebjsolutions.supalumnos.repository.AlumnoRepository;
import pe.ebjsolutions.supalumnos.usecases.IAlumno;

import java.util.List;


@Service
@RequiredArgsConstructor
public class AlumnoService implements IAlumno {

    private final AlumnoRepository repository;


    @Override
    public List<AlumnoResponse> list() {
        return repository.findAll().stream()
                .map(AlumnoMapper::toResponse)
                .toList();
    }
    @Override
    public AlumnoResponse get(Long codigo) {
        return AlumnoMapper.toResponse(repository.findById(codigo)
                .orElseThrow(() -> new AlumnoNotFoundException(codigo)));
    }

    @Override
    public AlumnoResponse create(AlumnoRequest request) {
        if(repository.existsById(request.getCodigo()))
        {throw new AlumnoCantBeCreatedException(request.getCodigo());}
        return AlumnoMapper.toResponse(repository.save(AlumnoMapper.toEntity(request)));
    }

    @Override
    public AlumnoResponse update(Long codigo, AlumnoRequest request) {
        if(repository.existsById(codigo)) {
            Alumno actualizado = AlumnoMapper.toEntity(request);
            actualizado.setCodigo(codigo);
            return AlumnoMapper.toResponse(repository.save(actualizado));
        }
        throw new AlumnoNotFoundException(codigo);
    }

    @Override
    public void delete(Long codigo) {
        repository.findById(codigo)
                .orElseThrow(() -> new AlumnoNotFoundException(codigo));
        repository.deleteById(codigo);
    }
}
