package pe.ebjsolutions.supalumnos.exception;

public class AlumnoNotFoundException  extends RuntimeException {

    public AlumnoNotFoundException(Long codigo){
        super("Alumno[" + codigo + "] no existe.");
    }
}
