package com.techlab.articulo.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "imagenes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder 
public class Imagen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 255, unique = true)
    private String url;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "articulo_id", nullable = false, unique = true)
    private Articulo articulo;

    @Override
    public String toString() {
        return "Imagen [id=" + id + ", url=" + url + "]";
    }

}
