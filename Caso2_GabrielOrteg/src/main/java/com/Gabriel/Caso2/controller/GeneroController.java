/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.controller;

import com.Gabriel.Caso2.domain.Genero;
import com.Gabriel.Caso2.service.GeneroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;



@Controller
@RequestMapping("/genero")
public class GeneroController {

    @Autowired
    private GeneroService generoService;

    @GetMapping("/listado")
    private String listado(Model model) {
        var generos = generoService.getGeneros(false);
        model.addAttribute("generos", generos);
        model.addAttribute("totalGeneros", generos.size());
        return "/genero/listado";
    }

    @GetMapping("/nuevo")
    public String generoNuevo(Genero genero) {
        return "/genero/modifica";
    }

    @PostMapping("/guardar")
    public String generoGuardar(Genero genero) {
        // Se guarda solo el género, sin manejo de imágenes
        generoService.save(genero);
        return "redirect:/genero/listado";
    }

    @GetMapping("/eliminar/{idGenero}")
    public String generoEliminar(Genero genero) {
        generoService.delete(genero);
        return "redirect:/genero/listado";
    }

    @GetMapping("/modificar/{idGenero}")
    public String generoModificar(Genero genero, Model model) {
        genero = generoService.getGenero(genero);
        model.addAttribute("genero", genero);
        return "/genero/modifica";
    }
}

