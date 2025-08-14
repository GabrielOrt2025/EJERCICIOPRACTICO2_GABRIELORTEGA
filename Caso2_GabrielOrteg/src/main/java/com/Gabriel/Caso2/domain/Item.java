/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.domain;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper=false)
public class Item extends Pelicula {
    private int cantidad; // Almacenar la cantidad de boletos de esta película

    public Item() {
    }

    public Item(Pelicula pelicula) {
        super.setIdPelicula(pelicula.getIdPelicula());
        super.setGenero(pelicula.getGenero());
        super.setTitulo(pelicula.getTitulo());
        super.setSinopsis(pelicula.getSinopsis());
        super.setPrecioEntrada(pelicula.getPrecioEntrada());
        super.setBoletosDisponibles(pelicula.getBoletosDisponibles());
        super.setRutaImagen(pelicula.getRutaImagen());
        super.setActivo(pelicula.isActivo());
        this.cantidad = 0; // Inicializamos la cantidad de boletos
    }
}


