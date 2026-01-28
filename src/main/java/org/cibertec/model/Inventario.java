package org.cibertec.model;

import java.io.Serializable;
import java.time.LocalDate;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "tb_inventario")
public class Inventario implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "nro_inventario")
    private int nroInventario;

    @Column(name = "fecha")
    private LocalDate fecha;

    @ManyToOne
    @JoinColumn(name = "id_prod", nullable = false)
    private Producto producto;

    @Column(name = "costo_ingreso")
    private double costoIngreso;

    @Column(name = "motivo_ingreso", nullable = false, length = 150)
    private String motivoIngreso;

    @Transient   
    private int estado;
}