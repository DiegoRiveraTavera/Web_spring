package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Division;
import com.example.demo.repository.DivisionesRepository;

import jakarta.validation.Valid;

@Controller
public class DivisionesController {

    @Autowired
    private DivisionesRepository divrepo;

    // ==========================
    // VISTA PRINCIPAL (TABLA)
    // ==========================
    @GetMapping("/consola/divisiones/tabla")
    public String divisionTabla(Model model) {
        List<Division> divisiones = divrepo.findAll();
        model.addAttribute("divisiones", divisiones);
        model.addAttribute("division", new Division());
        return "divisionesTabla";
    }

    // ==========================
    // CREAR / EDITAR (CLÁSICO)
    // ==========================
    @PostMapping("/consola/division/save")
    public String saveDivision(@Valid Division division, Errors errors) {
        if (errors.hasErrors()) {
            return "redirect:/consola/divisiones/tabla";
        }
        divrepo.save(division);
        return "redirect:/consola/divisiones/tabla";
    }

    @GetMapping("/consola/divisiones/edit/{id}")
    public String getEditDivision(Model model, @PathVariable("id") int id) {
        Division division = divrepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("División no encontrada"));
        model.addAttribute("division", division);
        model.addAttribute("divisiones", divrepo.findAll());
        return "divisionesTabla";
    }

    @PostMapping("/consola/divisiones/save")
    public String postMethodName(@Valid Division division, Errors errors) {
        if (errors.hasErrors()) {
            return "divisionForm";
        }
        divrepo.save(division);
        return "redirect:/consola/divisiones";
    }

    // ==========================
    // CREAR / EDITAR (AJAX)
    // ==========================
    @PostMapping(value = "/api/division/save",
                 consumes = "application/json",
                 produces = "application/json")
    public ResponseEntity<?> saveDivisionAsync(@Valid @RequestBody Division division, Errors errores) {
        if (errores.hasErrors()) {
            return ResponseEntity.badRequest()
                    .body(java.util.Map.of("success", false, "message", "Errores de validación"));
        }
        try {
            Division savedDivision = divrepo.save(division);
            return ResponseEntity.ok(java.util.Map.of(
                    "success", true,
                    "message", "División guardada correctamente",
                    "id", savedDivision.getId()
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(java.util.Map.of("success", false, "message", "Error al guardar la división"));
        }
    }

    // ==========================
    // OBTENER POR ID (AJAX)
    // ==========================
    @GetMapping("/consola/divisiones/{id}")
    @ResponseBody
    public Division obtenerDivision(@PathVariable Integer id) {
        return divrepo.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("División no encontrada"));
    }

    // ==========================
    // ACTUALIZAR (AJAX)
    // ==========================
    @PostMapping("/consola/divisiones/update")
    @ResponseBody
    public Division actualizarDivision(@RequestBody Division division) {
        Division guardada = divrepo.save(division);
        return guardada; // Se devuelve en JSON
    }
}
