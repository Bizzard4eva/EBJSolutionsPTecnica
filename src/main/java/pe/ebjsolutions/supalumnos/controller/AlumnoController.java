package pe.ebjsolutions.supalumnos.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import pe.ebjsolutions.supalumnos.entity.request.AlumnoRequest;
import pe.ebjsolutions.supalumnos.usecases.IAlumno;


@Controller
@RequestMapping("/alumnos")
@AllArgsConstructor
public class AlumnoController {

    private final IAlumno alumnoService;

    // Table
    @GetMapping
    public String listarAlumnos(Model model) {
        model.addAttribute("alumnos", alumnoService.list());
        return "alumnado";
    }
    // REGISTRO
    @GetMapping("/nuevo")
    public String mostrarRegistro(Model model) {
        model.addAttribute("alumno", new AlumnoRequest());
        return "alumno";
    }
    @PostMapping
    public String registrarAlumno(@ModelAttribute AlumnoRequest request) {
        alumnoService.create(request);
        return "redirect:/alumnos";
    }
    // EDITAR REGISTRO
    @GetMapping("/editar/{codigo}")
    public String editarAlumno(@PathVariable Long codigo,
                               Model model) {
        model.addAttribute("alumno", alumnoService.get(codigo));
        return "alumno";
    }
    @PostMapping("/actualizar/{codigo}")
    public String actualizarAlumno(@PathVariable Long codigo, @ModelAttribute AlumnoRequest request) {
        alumnoService.update(codigo, request);
        return "redirect:/alumnos";
    }
    // ELIMINAR
    @GetMapping("/eliminar/{codigo}")
    public String eliminarAlumno(@PathVariable Long codigo) {
        alumnoService.delete(codigo);
        return "redirect:/alumnos";
    }

}
