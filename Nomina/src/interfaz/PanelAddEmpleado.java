package interfaz;

import mundo.Persona;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PanelAddEmpleado extends JPanel implements ActionListener {

    VentanaPrincipal ventanaPrincipal;

    JTextField nombre;
    JTextField apellido;
    JTextField email;
    JTextField telefono;
    JTextField sueldo;
    JButton botonGuardar;
    JButton botonCancelar;

    public PanelAddEmpleado(VentanaPrincipal ventanaPrincipal) {
        this.ventanaPrincipal = ventanaPrincipal;

        setLayout(new GridLayout(3, 4, 10, 2)); // 4 filas, 2 columnas, con espacios

        nombre = new JTextField();
        apellido = new JTextField();
        email = new JTextField();
        telefono = new JTextField();
        sueldo = new JTextField();

        add(new JLabel("Apellido:"));
        add(nombre);

        add(new JLabel("Nombre:"));
        add(apellido);

        add(new JLabel("Teléfono:"));
        add(telefono);

        add(new JLabel("Email:"));
        add(email);

        add(new JLabel("Sueldo:"));
        add(sueldo);

        botonGuardar = new JButton("Guardar");
        botonGuardar.addActionListener(this);

        botonCancelar = new JButton("Cancelar");
        botonCancelar.addActionListener(this);

        add(botonGuardar);
        add(botonCancelar);
    }

    public void addEmpleado() {
        Persona persona = new Persona(nombre.getText(), apellido.getText(), email.getText(), telefono.getText(), sueldo.getText());
        ventanaPrincipal.addEmpleado(persona);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == botonGuardar) {
            addEmpleado();
        } else if (e.getSource() == botonCancelar) {
            nombre.setText(" ");
            apellido.setText(" ");
            email.setText(" ");
            telefono.setText(" ");
            sueldo.setText(" ");
        }

    }
}
