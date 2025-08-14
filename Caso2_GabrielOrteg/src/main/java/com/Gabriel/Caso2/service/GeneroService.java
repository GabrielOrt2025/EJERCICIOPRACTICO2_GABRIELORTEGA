/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.service;

import com.Gabriel.Caso2.domain.Genero;
import java.util.List;

public interface GeneroService {

    public List<Genero> getGeneros(boolean activo);

    // Se obtiene un Genero, a partir del id de un genero
    public Genero getGenero(Genero genero);
    
    // Se inserta un nuevo genero si el id del genero está vacío
    // Se actualiza un genero si el id del genero NO está vacío
    public void save(Genero genero);
    
    // Se elimina el genero que tiene el id pasado por parámetro
    public void delete(Genero genero);
}
