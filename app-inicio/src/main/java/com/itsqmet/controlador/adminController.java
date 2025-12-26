package com.itsqmet.controlador;

import com.itsqmet.entity.Usuario;
import com.itsqmet.entity.Curso;
import com.itsqmet.repository.UsuarioRepository;
import com.itsqmet.repository.CursoRepository;
import com.itsqmet.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class adminController {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    @Autowired
    private UsuarioService usuarioService;

    @GetMapping("/dashboard")
    public String dashboard(Model model) {

        List<Usuario> usuarios = usuarioRepository.findAll();
        model.addAttribute("usuarios", usuarios);
        return "admin/dashboard"; // templates/admin/dashboard.html
    }

    // 2. Gestionar
    @GetMapping("/usuarios")
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "admin/usuarios";
    }

    // 3. Crear
    @PostMapping("/usuarios/registrar")
    public String registrarUsuario(@ModelAttribute Usuario usuario) {
        // Utilizamos el service para asegurar que la contraseña se cifre
        usuarioService.registrarUsuario(usuario);
        return "redirect:/admin/dashboard";
    }

    // 4. Eliminar Curso
    @PostMapping("/cursos/eliminar/{id}")
    public String eliminarCurso(@PathVariable Long id) {
        cursoRepository.deleteById(id);
        return "redirect:/admin/dashboard";
    }
}
