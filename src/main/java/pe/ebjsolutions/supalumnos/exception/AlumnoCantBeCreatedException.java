package pe.ebjsolutions.supalumnos.exception;

public class AlumnoCantBeCreatedException extends  RuntimeException {

    public AlumnoCantBeCreatedException(Long codigo) {
        super("Alumno[" + codigo + "] ya existe en la base de datos.");
    }
}
