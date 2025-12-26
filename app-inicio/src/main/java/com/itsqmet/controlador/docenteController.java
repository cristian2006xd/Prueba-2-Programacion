package com.itsqmet.controlador;

import com.itsqmet.entity.Curso;
import com.itsqmet.repository.CursoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/docente")
public class docenteController {

    @Autowired
    private CursoRepository cursoRepository;

    // 1. Listar cursos (Permitido para DOCENTE)
    @GetMapping("/cursos")
    public String listarCursos(Model model) {
        List<Curso> cursos = cursoRepository.findAll();
        model.addAttribute("cursos", cursos);
        return "docente/cursos"; // Retorna la vista en templates/docente/cursos.html
    }

    // 2. Formulario para Crear curso (Permitido para DOCENTE)
    @GetMapping("/cursos/nuevo")
    public String formularioCrear(Model model) {
        model.addAttribute("curso", new Curso());
        return "docente/form-curso";
    }

    // 3. Guardar/Registrar curso (Permitido para DOCENTE)
    @PostMapping("/cursos/registrar")
    public String guardarCurso(@ModelAttribute Curso curso) {
        cursoRepository.save(curso);
        return "redirect:/docente/cursos";
    }

    // 4. Formulario para Editar curso (Permitido para DOCENTE)
    @GetMapping("/cursos/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Curso curso = cursoRepository.findById(id).orElse(null);
        model.addAttribute("curso", curso);
        return "docente/form-curso";
    }
}