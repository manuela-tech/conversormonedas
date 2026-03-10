package com.alura.conversor;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class miniMenu {
	public static void mostrar (ConsultaApi api) {
		JFrame frame = new JFrame("Conversor rapido");
		frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		frame.setSize(420,160);
		frame.setLocationRelativeTo(null);
		
		JTextField cantidadField = new JTextField("100");
		JButton btnUsdMxn = new JButton("Convertir USD -> MXN");
		JButton btnConsola = new JButton("Modo consola");
		
		JLabel resultado = new JLabel(" ");
		resultado.setForeground(new Color(20,90,20));
		
		 btnUsdMxn.addActionListener(e -> {
	            try {
	                String txt = cantidadField.getText().trim().replace(",", ".");
	                double cantidad = Double.parseDouble(txt);

	                if (cantidad <= 0) {
	                    JOptionPane.showMessageDialog(frame, "La cantidad debe ser > 0");
	                    return;
	                }

	                RConvertidor moneda = api.consultar("USD", "MXN", cantidad);
	                resultado.setText(String.format("%.2f USD = %.2f MXN",
	                        cantidad, moneda.conversion_result()));

	            } catch (Exception ex) {
	                JOptionPane.showMessageDialog(frame, "Error: " + ex.getMessage());
	            }
	        });

	        btnConsola.addActionListener(e -> frame.dispose());

	        JPanel panel = new JPanel(new GridLayout(4, 1, 8, 8));
	        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
	        panel.add(new JLabel("Cantidad:"));
	        panel.add(cantidadField);

	        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
	        botones.add(btnUsdMxn);
	        botones.add(btnConsola);

	        panel.add(botones);
	        panel.add(resultado);

	        frame.setContentPane(panel);
	        frame.setVisible(true);

	        // Bloquea hasta que el usuario cierre o pulse "Modo consola"
	        while (frame.isDisplayable()) {
	            try { Thread.sleep(100); } catch (InterruptedException ignored) {}
	        }
	    }
	}
	
