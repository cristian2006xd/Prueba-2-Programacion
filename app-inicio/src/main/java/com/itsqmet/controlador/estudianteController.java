package com.itsqmet.controlador;

import com.itsqmet.entity.Curso;
import com.itsqmet.entity.Inscripcion;
import com.itsqmet.entity.Usuario;
import com.itsqmet.repository.CursoRepository;
import com.itsqmet.repository.InscripcionRepository;
import com.itsqmet.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/estudiante")
public class estudianteController {

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private InscripcionRepository inscripcionRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/miscursos")
    public String verMisCursos(Authentication authentication, Model model) {
        String username = authentication.getName();

        model.addAttribute("inscripciones", inscripcionRepository.findAll());
        return "estudiante/miscursos"; // templates/estudiante/miscursos.html
    }

    // 2. Listar todos los cursos
    @GetMapping("/cursos")
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoRepository.findAll());
        return "estudiante/lista-cursos";
    }

    // 3. Inscribirse en un curso
    @PostMapping("/inscribir/{cursoId}")
    public String inscribir(Authentication authentication, @PathVariable Long cursoId) {

        Inscripcion inscripcion = new Inscripcion();
        inscripcion.setFecha(LocalDate.now());

        Curso curso = cursoRepository.findById(cursoId).orElse(null);
        Usuario estudiante = usuarioRepository.findByUsername(authentication.getName()).orElse(null);

        if (curso != null && estudiante != null) {
            inscripcion.setCurso(curso);
            inscripcion.setUsuario(estudiante);
            inscripcionRepository.save(inscripcion);
        }
        return "redirect:/estudiante/miscursos";
    }
}
