/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.service;

import com.Gabriel.Caso2.domain.Pelicula;
import java.util.List;

public interface PeliculaService {

    public List<Pelicula> getPeliculas(boolean activo);

    // Se obtiene una Pelicula, a partir del id de una pelicula
    public Pelicula getPelicula(Pelicula pelicula);
    
    // Se inserta una nueva pelicula si el id de la pelicula está vacío
    // Se actualiza una pelicula si el id de la pelicula NO está vacío
    public void save(Pelicula pelicula);
    
    // Se elimina la pelicula que tiene el id pasado por parámetro
    public void delete(Pelicula pelicula);
    
    
}
