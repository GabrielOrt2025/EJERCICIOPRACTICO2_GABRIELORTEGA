package com.Gabriel.Caso2.domain;

import java.io.Serializable;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="pelicula")
public class Pelicula implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id_pelicula")
    private Long idPelicula;

    @Column(name="titulo", nullable = false, length = 50)
    private String titulo;

    @Column(name="sinopsis", length = 1600)
    private String sinopsis;

    @Column(name="precio_entrada")
    private double precioEntrada;

    @Column(name="boletos_disponibles")
    private int boletosDisponibles;

    @Column(name="ruta_imagen", length = 1024)
    private String rutaImagen;

    @Column(name="activo")
    private boolean activo;

    @ManyToOne
    @JoinColumn(name="id_genero", nullable = false)
    private Genero genero;

    public Pelicula() {}

    public Pelicula(String titulo, boolean activo) {
        this.titulo = titulo;
        this.activo = activo;
    }
}

