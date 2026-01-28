package org.cibertec.app;

import java.util.List;

import org.cibertec.controlador.InventarioJpaController;
import org.cibertec.model.Inventario;

public class ListadoBerrios {

    public static void main(String[] args) {

        InventarioJpaController invDao = new InventarioJpaController();
        List<Inventario> lista = invDao.findInventarioEntities();

        System.out.println("===== LISTADO DE INVENTARIOS =====");

        for (Inventario inv : lista) {
            System.out.println(
                "Nro: " + inv.getNroInventario() +
                " | Fecha: " + inv.getFecha() +
                " | Producto: " + inv.getProducto().getNomProd() +
                " | Categoria: " + inv.getProducto().getCategoria().getIdCategoria() +
                " | Costo: " + inv.getCostoIngreso()
            );
        }
    }
}