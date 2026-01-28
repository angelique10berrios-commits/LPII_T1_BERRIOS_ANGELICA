package org.cibertec.app;

import java.awt.EventQueue;
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.util.List;
import java.awt.event.ActionEvent;

import org.cibertec.controlador.*;
import org.cibertec.model.*;

public class RegistroBerrios extends JFrame {

    private JPanel contentPane;
    private JComboBox<Producto> cboProducto;
    private JTextField txtCosto;
    private JTextField txtMotivo;
    private JTextArea txtSalida;

    private ProductoJpaController jpaProducto;
    private InventarioJpaController jpaInventario;

  
    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            RegistroBerrios frame = new RegistroBerrios();
            frame.setVisible(true);
        });
    }

   
    public RegistroBerrios() {

        jpaProducto = new ProductoJpaController();
        jpaInventario = new InventarioJpaController();

        setTitle("Registro de Inventario");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 460, 390);
        contentPane = new JPanel();
        contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
        contentPane.setLayout(null);
        setContentPane(contentPane);

        JLabel lblProducto = new JLabel("Producto:");
        lblProducto.setBounds(10, 20, 100, 14);
        contentPane.add(lblProducto);

        cboProducto = new JComboBox<>();
        cboProducto.setBounds(120, 16, 250, 22);
        contentPane.add(cboProducto);

        JLabel lblCosto = new JLabel("Costo Ingreso:");
        lblCosto.setBounds(10, 55, 100, 14);
        contentPane.add(lblCosto);

        txtCosto = new JTextField();
        txtCosto.setBounds(120, 52, 100, 20);
        contentPane.add(txtCosto);

        JLabel lblMotivo = new JLabel("Motivo:");
        lblMotivo.setBounds(10, 90, 100, 14);
        contentPane.add(lblMotivo);

        txtMotivo = new JTextField();
        txtMotivo.setBounds(120, 87, 250, 20);
        contentPane.add(txtMotivo);

        JButton btnRegistrar = new JButton("Registrar");
        btnRegistrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                registrar();
            }
        });
        btnRegistrar.setBounds(330, 120, 100, 23);
        contentPane.add(btnRegistrar);

        JButton btnListado = new JButton("Listado");
        btnListado.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                listado();
            }
        });
        btnListado.setBounds(10, 310, 100, 23);
        contentPane.add(btnListado);

        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBounds(10, 155, 420, 145);
        contentPane.add(scrollPane);

        txtSalida = new JTextArea();
        scrollPane.setViewportView(txtSalida);

        llenaCombo();
    }

  
    void llenaCombo() {
        cboProducto.removeAllItems();
        cboProducto.addItem(null);

        List<Producto> lista = jpaProducto.findAllProducto();
        for (Producto p : lista) {
            cboProducto.addItem(p);
        }
    }

   
    void registrar() {

        try {
            Producto prod = (Producto) cboProducto.getSelectedItem();

            if (prod == null) {
                JOptionPane.showMessageDialog(null, "Seleccione un producto");
                return;
            }

            Inventario inv = new Inventario();
            inv.setProducto(prod);
            inv.setFecha(LocalDate.now()); // FECHA DEL SISTEMA
            inv.setCostoIngreso(Double.parseDouble(txtCosto.getText()));
            inv.setMotivoIngreso(txtMotivo.getText());
            inv.setEstado(1);

            jpaInventario.registrar(inv);
            JOptionPane.showMessageDialog(null, "Inventario registrado correctamente");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al registrar inventario");
            e.printStackTrace();
        }
    }

    
    void listado() {

        txtSalida.setText("");
        List<Inventario> lista = jpaInventario.findAllInventario();

        for (Inventario i : lista) {
            txtSalida.append("Nro Inventario: " + i.getNroInventario() + "\n");
            txtSalida.append("Fecha: " + i.getFecha() + "\n");
            txtSalida.append("Producto: " + i.getProducto().getNomProd() + "\n");
            txtSalida.append("Categoria: " +
                    i.getProducto().getCategoria().getIdCategoria() + "\n");
            txtSalida.append("Costo Ingreso: " + i.getCostoIngreso() + "\n");
            txtSalida.append("************************************\n");
        }
    }
}