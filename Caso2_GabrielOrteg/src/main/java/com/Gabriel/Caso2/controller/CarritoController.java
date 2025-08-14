/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.controller;

import com.Gabriel.Caso2.domain.*;
import com.Gabriel.Caso2.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;
import java.util.ArrayList;

@Controller
public class CarritoController {

    @Autowired
    private ItemService itemService;

    @Autowired
    private PeliculaService peliculaService; 

    // Para ver el carrito
    @GetMapping("/carrito/listado")
    public String inicio(Model model) {
        var items = itemService.gets();
        if (items == null) {
            items = new ArrayList<>();  
        }
        model.addAttribute("items", items);

        double carritoTotalVenta = 0;
        for (Item i : items) {
            carritoTotalVenta += (i.getCantidad() * i.getPrecioEntrada());
        }
        model.addAttribute("carritoTotal", carritoTotalVenta);

        return "/carrito/listado";
    }

    @GetMapping("/carrito/agregar/{idPelicula}")
    public ModelAndView agregarItem(Model model, Item item) {
        Item item2 = itemService.get(item);
        if (item2 == null) {
            Pelicula pelicula = peliculaService.getPelicula(item);
            item2 = new Item(pelicula);
        }
        itemService.save(item2);

        var lista = itemService.gets();
        int totalCarritos = 0;
        double carritoTotalVenta = 0;
        for (Item i : lista) {
            totalCarritos += i.getCantidad();
            carritoTotalVenta += (i.getCantidad() * i.getPrecioEntrada());
        }

        model.addAttribute("listaItems", lista);
        model.addAttribute("listaTotal", totalCarritos);
        model.addAttribute("carritoTotal", carritoTotalVenta);

        return new ModelAndView("/carrito/fragmentos :: verCarrito");
    }

    // Para modificar un producto del carrito
    @GetMapping("/carrito/modificar/{idPelicula}")
    public String modificarItem(Item item, Model model) {
        item = itemService.get(item);
        model.addAttribute("item", item);
        return "/carrito/modificar";
    }

    // Para eliminar un elemento del carrito
    @GetMapping("/carrito/eliminar/{idPelicula}")
    public String eliminarItem(Item item) {
        itemService.delete(item);
        return "redirect:/carrito/listado";
    }

    // Para actualizar un producto del carrito (cantidad)
    @PostMapping("/carrito/guardar")
    public String guardarItem(Item item) {
        itemService.update(item);
        return "redirect:/carrito/listado";
    }

    // Para facturar los productos del carrito
    @GetMapping("/facturar/carrito")
    public String facturarCarrito() {
        itemService.facturar();
        return "redirect:/";
    }
}






