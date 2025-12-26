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

    // 1. Listar cursos
    @GetMapping("/cursos")
    public String listarCursos(Model model) {
        List<Curso> cursos = cursoRepository.findAll();
        model.addAttribute("cursos", cursos);
        return "/cursos";
    }

    // 2. Formulario para Crear curso
    @GetMapping("/cursos/nuevo")
    public String formularioCrear(Model model) {
        model.addAttribute("curso", new Curso());
        return "docente/form-curso";
    }

    // 3. Guardar
    @PostMapping("/cursos/registrar")
    public String guardarCurso(@ModelAttribute Curso curso) {
        cursoRepository.save(curso);
        return "redirect:/docente/cursos";
    }

    // 4. Formulario para Editar curso
    @GetMapping("/cursos/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Curso curso = cursoRepository.findById(id).orElse(null);
        model.addAttribute("curso", curso);
        return "/form.curso";
    }
}