package com.itsqmet.controlador;

import com.itsqmet.entity.Usuario;
import com.itsqmet.repository.UsuarioRepository;
import com.itsqmet.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/usuarios")
public class usuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // 1. Mostrar el formulario de registro (Punto 5 y 6)
    @GetMapping("/formUsuario")
    public String mostrarFormulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "pages/formUsuario"; // Ubicación: templates/pages/formUsuario.html
    }

    // 2. Procesar el registro cifrando la contraseña (Punto 6)
    @PostMapping("/registrarUsuario")
    public String registrarUsuario(@ModelAttribute Usuario usuario) {
        // Llamamos al servicio que tiene el PasswordEncoder de BCrypt
        usuarioService.registrarUsuario(usuario);
        return "redirect:/login"; // Tras registrarse, va al login
    }

    // 3. Listar usuarios (Opcional, útil para el Admin)
    @GetMapping
    public String listarUsuarios(Model model) {
        model.addAttribute("usuarios", usuarioRepository.findAll());
        return "admin/usuarios";
    }
}