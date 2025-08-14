/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.Gabriel.Caso2.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;  
import lombok.Data;


@Data
@Entity
@Table(name = "genero")
public class Genero implements Serializable {
    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_genero")
    private Long idGenero;

    private String descripcion;

    @Column(name = "ruta_imagen")
    private String rutaImagen;
    private boolean activo;


    @OneToMany
    @JoinColumn(name = "id_genero")
    private List<Pelicula> peliculas;


    public Genero() {
    }

   
    public Genero(String descripcion, boolean activo) {
        this.descripcion = descripcion;
        this.activo = activo;
    }
}