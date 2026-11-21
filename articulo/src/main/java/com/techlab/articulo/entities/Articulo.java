package com.techlab.articulo.entities;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

import org.hibernate.annotations.UpdateTimestamp;
import org.hibernate.annotations.CreationTimestamp;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "articulos")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor 
@Builder 
public class Articulo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, length = 80)
    private String titulo;
    @Column(nullable = false, length = 120)
    private String descripcion;
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;
    @Column(nullable = false, unique = true, length = 10)
    private String codigoUnico;
    @Column(nullable = false)
    @Builder.Default
    private boolean activo = true;
    @Column(nullable = false)
    private int stock;
    @CreationTimestamp
	@Column(nullable = false, updatable = false)
	private LocalDateTime createdAt;
	@UpdateTimestamp
	@Column(nullable = false)
	private LocalDateTime updatedAt;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "categoria_id",nullable = false)
    private Categoria categoria;

    @OneToOne(cascade = CascadeType.ALL,mappedBy = "articulo",orphanRemoval = true)
    private Imagen imagen;

    @ManyToMany
    @JoinTable(name = "articulos_proveedores", joinColumns = @JoinColumn(name = "articulo_id"),
                inverseJoinColumns = @JoinColumn(name = "proveedor_id"))
    @Builder.Default
    private Set<Proveedor> proveedores = new HashSet<>();

    @ManyToMany
    @JoinTable(name = "articulos_etiquetas", joinColumns = @JoinColumn(name = "articulo_id"),
                inverseJoinColumns = @JoinColumn(name = "etiqueta_id"))
    @Builder.Default
    private Set<Etiqueta> etiquetas = new HashSet<>();

    @Override
    public String toString() {
        return "Articulo [id=" + id + ", titulo=" + titulo + ", descripcion=" + descripcion + ", precio=" + precio
                + ", codigoUnico=" + codigoUnico + ", activo=" + activo + ", stock=" + stock + "]";
    }

    public void setImagen(Imagen imagen) {
    this.imagen = imagen;
    if (imagen != null) {
        imagen.setArticulo(this);
    }
}
    

    
}
