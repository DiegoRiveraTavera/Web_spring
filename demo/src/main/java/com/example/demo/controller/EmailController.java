package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.dto.EmailDTO;
import com.example.demo.service.EmailService;

@Controller
public class EmailController {

    @Autowired
    private EmailService emailService;

    @GetMapping("/email/form")
    public String form(Model model, EmailDTO emailDTO) {
        model.addAttribute("emailDTO", emailDTO);
        return "/emailForm";
    }
/* 
    @GetMapping("/contraseña")
    public String contraseña(Model model, EmailDTO emailDTO) {
        model.addAttribute("emailDTO", emailDTO);
        return "/recuperarContraseña";
    }
    */
 
    @Async
@PostMapping("/email/enviar")
public String page(@ModelAttribute EmailDTO emailDTO) {
    try {
        emailService.enviarHtmlEmail(emailDTO);
    } catch (Exception e) {
        System.out.println("Error al enviar el correo: " + e.getMessage());
    }
    // Redirige a la página de recuperación con un parámetro que indica el paso
    return "redirect:/email/form?step=2";
}


}