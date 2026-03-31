package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Anexos;
import com.example.demo.repository.AnexosRepository;

import jakarta.validation.Valid;

@Controller
public class AnexosController {

    @Autowired
    private AnexosRepository anexosrepo;

    @GetMapping("/consola/anexos/add")
    public String getFormulario(Model model) {

        List<Anexos> listaAnexos = anexosrepo.findAll();
        model.addAttribute("anexos", listaAnexos);

        model.addAttribute("anexo", new Anexos());

        return "anexosForm";
    }

     @GetMapping("/anexos/tabla")
    public String getTabla(Model model) {

        List<Anexos> listaAnexos = anexosrepo.findAll();
        model.addAttribute("anexos", listaAnexos);

        model.addAttribute("anexo", new Anexos());

        return "anexosTabla";
    }

   @PostMapping("/consola/anexos/save")
public String guardarAnexo(@Valid Anexos anexo, Errors errors, Model model) {

    if (errors.hasErrors()) {

        List<Anexos> listaAnexos = anexosrepo.findAll();
        model.addAttribute("anexos", listaAnexos);

        model.addAttribute("anexo", anexo); 

        return "anexosForm";
    }

    anexosrepo.save(anexo);

    return "redirect:/consola/anexos/tabla";
}

@GetMapping("/consola/anexos/edit/{id}")
public String editarAnexo(@PathVariable("id") int id, Model model) {

    Anexos anexo = anexosrepo.findById(id)
        .orElseThrow(() -> new IllegalArgumentException("Anexo no encontrado"));

    model.addAttribute("anexo", anexo);

    return "anexosForm"; // reutilizamos el mismo form
}

@GetMapping("/consola/anexos/delete/{id}")
public String eliminarAnexo(@PathVariable("id") int id) {

    anexosrepo.deleteById(id);

    return "redirect:/consola/anexos/tabla";
}
}