/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.controller;

import com.Gabriel.Caso2.domain.Genero;
import com.Gabriel.Caso2.domain.Pelicula;
import com.Gabriel.Caso2.service.GeneroService;
import com.Gabriel.Caso2.service.PeliculaService;
import com.Gabriel.Caso2.service.impl.FireBaseStorageServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/pelicula")
public class PeliculaController {

    @Autowired
    private PeliculaService peliculaService;

    @Autowired
    private GeneroService generoService;

    @Autowired
    private FireBaseStorageServiceImpl firebaseStorageService;

    @GetMapping("/listado")
    private String listado(Model model) {
        var peliculas = peliculaService.getPeliculas(false);
        model.addAttribute("peliculas", peliculas);

        var generos = generoService.getGeneros(false);
        model.addAttribute("generos", generos);

        model.addAttribute("totalPeliculas", peliculas.size());
        model.addAttribute("pelicula", new Pelicula());
        return "/pelicula/listado";
    }

    @GetMapping("/listado/{idGenero}")
    public String listado(Model model, Genero genero) {
        var peliculas = generoService.getGenero(genero).getPeliculas();
        var generos = generoService.getGeneros(false);
        model.addAttribute("peliculas", peliculas);
        model.addAttribute("totalPeliculas", peliculas.size());
        model.addAttribute("generos", generos);
        return "/pelicula/listado";
    }

    @GetMapping("/nuevo")
    public String peliculaNueva(Pelicula pelicula) {
        return "/pelicula/modifica";
    }

    @PostMapping("/guardar")
    public String peliculaGuardar(Pelicula pelicula,
            @RequestParam("imagenFile") MultipartFile imagenFile) {
        if (pelicula.getIdPelicula() != null && imagenFile.isEmpty()) {
            Pelicula conservar = peliculaService.getPelicula(pelicula);
            if (conservar != null) {
                pelicula.setRutaImagen(conservar.getRutaImagen());
            }
        }
        if (!imagenFile.isEmpty()) {
            peliculaService.save(pelicula);
            pelicula.setRutaImagen(
                firebaseStorageService.cargarImagen(
                    imagenFile,
                    "pelicula",
                    pelicula.getIdPelicula())
            );
        }

        peliculaService.save(pelicula);

        return "redirect:/pelicula/listado";
    }

    @GetMapping("/eliminar/{idPelicula}")
    public String peliculaEliminar(Pelicula pelicula) {
        peliculaService.delete(pelicula);
        return "redirect:/pelicula/listado";
    }

    @GetMapping("/modificar/{idPelicula}")
    public String peliculaModificar(Pelicula pelicula, Model model) {
        pelicula = peliculaService.getPelicula(pelicula);
        model.addAttribute("pelicula", pelicula);

        var generos = generoService.getGeneros(false);
        model.addAttribute("generos", generos);

        return "/pelicula/modifica";
    }

    @GetMapping("/ver/{idPelicula}")
    public String peliculaVer(Pelicula pelicula, Model model) {
        pelicula = peliculaService.getPelicula(pelicula);
        if (pelicula == null) {
            return "redirect:/pelicula/listado";
        }
        model.addAttribute("pelicula", pelicula);

        var generos = generoService.getGeneros(false);
        model.addAttribute("generos", generos);

        return "/pelicula/ver";
    }
}
