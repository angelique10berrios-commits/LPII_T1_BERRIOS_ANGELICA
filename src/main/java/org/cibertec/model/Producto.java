package org.cibertec.model;

import java.io.Serializable;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tb_productos")
public class Producto implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_prod")
    private int idProd;

    @Column(name = "nom_prod", nullable = false, length = 100)
    private String nomProd;

    @Column(name = "stock_actual")
    private int stockActual;

    @ManyToOne
    @JoinColumn(name = "id_cate", nullable = false)
    private Categoria categoria;

    @Override
    public String toString() {
        return idProd + " - " + nomProd;
    }
}