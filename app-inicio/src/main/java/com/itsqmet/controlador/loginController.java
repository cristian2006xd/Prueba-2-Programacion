package com.itsqmet.controlador;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/login")
public class loginController {

    @GetMapping
    public String login() {
        return "pages/login";
    }

    @GetMapping("/postLogin")
    public String dirigirPorRol(Authentication authentication) {

        User usuario = (User) authentication.getPrincipal();

        String role = usuario.getAuthorities().stream()
                .map(grantedAuthority -> grantedAuthority.getAuthority())
                .findFirst()
                .orElse("");

        if (role.equals("ROLE_ADMIN")) {
            return "redirect:/admin/dashboard";
        } else if (role.equals("ROLE_DOCENTE")) {
            return "redirect:/docente/cursos";
        } else if (role.equals("ROLE_ESTUDIANTE")) {
            return "redirect:/estudiante/miscursos";
        }

        return "redirect:/login?error";
    }
}
