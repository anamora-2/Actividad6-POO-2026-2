/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.programadecontactos;
import java.awt.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import javax.swing.*;
/**
 *
 * @author anamo
 */
public class FormularioContactos extends JFrame {

    private JTextField txtNombre;
    private JTextField txtNumero;
    private JTextArea txtAreaSalida;
    private JButton btnCreate, btnRead, btnUpdate, btnDelete, btnLimpiar;

    public FormularioContactos() {
        initComponents();
    }

    private void initComponents() {
        setTitle("Gestión de Contactos");
        setSize(540, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelCampos = new JPanel(new GridLayout(2, 2, 10, 10));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        panelCampos.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelCampos.add(txtNombre);

        panelCampos.add(new JLabel("Número:"));
        txtNumero = new JTextField();
        panelCampos.add(txtNumero);

        add(panelCampos, BorderLayout.NORTH);

        txtAreaSalida = new JTextArea();
        txtAreaSalida.setEditable(false);
        txtAreaSalida.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scrollPane = new JScrollPane(txtAreaSalida);
        scrollPane.setBorder(BorderFactory.createTitledBorder("Lista de Contactos (Contactos.txt)"));
        add(scrollPane, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        btnCreate = new JButton("Crear");
        btnRead = new JButton("Leer");
        btnUpdate = new JButton("Actualizar");
        btnDelete = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        panelBotones.add(btnCreate);
        panelBotones.add(btnRead);
        panelBotones.add(btnUpdate);
        panelBotones.add(btnDelete);
        panelBotones.add(btnLimpiar);

        add(panelBotones, BorderLayout.SOUTH);

        btnCreate.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String numero = txtNumero.getText().trim();
            if (nombre.isEmpty() || numero.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese el nombre y el número.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String[] data = { nombre, numero };
            String salida = ejecutarClase(() -> Crear.main(data));
            JOptionPane.showMessageDialog(this, salida, "Crear Contacto", JOptionPane.INFORMATION_MESSAGE);
            mostrarContactos();
        });

        btnRead.addActionListener(e -> mostrarContactos());

        btnUpdate.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String numero = txtNumero.getText().trim();
            if (nombre.isEmpty() || numero.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese el nombre a actualizar y el nuevo número.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String[] data = { nombre, numero };
            String salida = ejecutarClase(() -> Actualizar.main(data));
            JOptionPane.showMessageDialog(this, salida, "Actualizar Contacto", JOptionPane.INFORMATION_MESSAGE);
            mostrarContactos();
        });

        btnDelete.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            if (nombre.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, ingrese el nombre del contacto a eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            String[] data = { nombre };
            String salida = ejecutarClase(() -> Eliminar.main(data));
            JOptionPane.showMessageDialog(this, salida, "Eliminar Contacto", JOptionPane.INFORMATION_MESSAGE);
            mostrarContactos();
        });

        btnLimpiar.addActionListener(e -> {
            txtNombre.setText("");
            txtNumero.setText("");
        });
    }

    private void mostrarContactos() {
        String salida = ejecutarClase(() -> Leer.main(new String[]{}));
        txtAreaSalida.setText(salida.isEmpty() ? "El archivo Contactos.txt está vacío." : salida);
    }

    private String ejecutarClase(Runnable accion) {
        PrintStream consolaOriginal = System.out;
        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        System.setOut(new PrintStream(buffer));
        try {
            accion.run();
        } finally {
            System.setOut(consolaOriginal);
        }
        return buffer.toString().trim();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormularioContactos().setVisible(true));
    }
}
