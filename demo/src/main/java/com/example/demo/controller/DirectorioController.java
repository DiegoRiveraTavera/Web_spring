package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.Anexos;
import com.example.demo.model.Directorio;
import com.example.demo.repository.DirectorioRepository;

@Controller
public class DirectorioController {

    @Autowired
    private DirectorioRepository direcrepo;

     @GetMapping("/directorio/tabla")
    public String getTabla(Model model) {

        List<Directorio> listaDirectorios = direcrepo.findAll();
        model.addAttribute("directorios", listaDirectorios);

        model.addAttribute("directorio", new Directorio());

        return "directorioTabla";
    }

    @GetMapping("/consola/directorio/form")
public String mostrarFormulario(Model model) {
    model.addAttribute("directorio", new Directorio());
    return "directorioForm";
}

@PostMapping("/consola/directorio/save")
public String guardar(Directorio directorio) {
    direcrepo.save(directorio);
    return "redirect:/consola/directorio/tabla";
}

@GetMapping("/consola/directorio/editar/{id}")
public String editar(@PathVariable int id, Model model) {
    Directorio directorio = direcrepo.findById(id).orElse(null);
    model.addAttribute("directorio", directorio);
    return "directorioForm";
}

@GetMapping("/consola/directorio/eliminar/{id}")
public String eliminar(@PathVariable int id) {
    direcrepo.deleteById(id);
    return "redirect:/consola/directorio/tabla";
}

}
