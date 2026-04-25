package com.daw.cinemadaw.controller;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.daw.cinemadaw.domain.user.Role;
import com.daw.cinemadaw.domain.user.User;
import com.daw.cinemadaw.repository.UserRepository;


@Controller
public class RegisterController {

    private final UserRepository userRepository;

    private final BCryptPasswordEncoder passwordEncoder;

    public RegisterController(UserRepository userRepository, BCryptPasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    
    @GetMapping("/register")
    public String mostrarFormulari() {
        return "register"; 
    }

    /**
     * POST /register
     * Processa el formulari de registre.
     *
     * Flux:
     * 1. Comprovem si el username ja existeix a la BD.
     * 2. Si existeix -> redirigim amb error per informar l'usuari.
     * 3. Si no existeix -> creem el User, encriptem la contrasenya, assignem rol CLIENT i guardem.
     * 4. Redirigim al login amb un missatge d'exit.
     *
     * @param username  El nom d'usuari escollit
     * @param password  La contrasenya en text pla (s'encriptara antes de guardar)
     */
    @PostMapping("/register")
    public String processarRegistre(@RequestParam("username") String username,
                                    @RequestParam("password") String password,
                                    Model model) {

        if (userRepository.findByUsername(username).isPresent()) {
            return "redirect:/register?error=exists";
        }

        User nouUsuari = new User();
        nouUsuari.setUsername(username);

        nouUsuari.setPassword(passwordEncoder.encode(password));

        nouUsuari.setRole(Role.CLIENT);

        userRepository.save(nouUsuari);

        return "redirect:/login?registered";
    }
}
