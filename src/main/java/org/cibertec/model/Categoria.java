package org.cibertec.model;

import java.io.Serializable;
import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tb_categorias")
public class Categoria implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idCategoria;

    @Column(nullable = false)
    private String descripcion;

    @Enumerated(EnumType.STRING)
    @Column(name = "frecuencia_compra", nullable = false)
    private EnumFrecuenciaCompra frecuenciaCompra;

    @Override
    public String toString() {
        return idCategoria + " - " + descripcion;
    }
}