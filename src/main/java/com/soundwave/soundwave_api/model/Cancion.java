package com.soundwave.soundwave_api.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "canciones")
public class Cancion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String titulo;
    private String artista;
    private String album;
    private String genero;
    private String duracion;

    @Column(name = "url_preview")
    private String urlPreview;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;
}