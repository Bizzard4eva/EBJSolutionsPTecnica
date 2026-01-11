package pe.ebjsolutions.supalumnos.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import pe.ebjsolutions.supalumnos.entity.request.AlumnoRequest;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public String ExceptionHandler(Exception e, Model model) {
        model.addAttribute("alumno", new AlumnoRequest());
        model.addAttribute("error", e.getMessage());
        return "alumno";
    }
}
