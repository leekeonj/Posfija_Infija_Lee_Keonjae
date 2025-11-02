package View;

import javax.swing.*;

import Model.ExprePostfija;

import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame {

    private JTextField txtInfija;
    private JTextArea txtResultado;
    private JButton btnPostfija, btnEvaluar, btnPrefija;
    
    public JButton getBtnPostfija() {
        return btnPostfija;
    }

    public JButton getBtnEvaluar() {
        return btnEvaluar;
    }

    public JButton getBtnPrefija() {
        return btnPrefija;
    }

    public JTextField getTxtInfija() {
        return txtInfija;
    }

    public JTextArea getTxtResultado() {
        return txtResultado;
    }

	public static void main1(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					VentanaPrincipal frame = new VentanaPrincipal();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}
	
    public VentanaPrincipal() {
    	setAutoRequestFocus(false);
        setTitle("Expresion converter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 320);
        setLocationRelativeTo(null);
        getContentPane().setLayout(new BorderLayout(10, 10));

        // ======= BUTTON PANEL=======
        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(null);
        getContentPane().add(panelBotones, BorderLayout.CENTER);
                                        
        JPanel panel = new JPanel();
        panel.setBackground(new Color(92, 145, 175));
        panel.setBounds(-2, 0, 598, 40);
        panelBotones.add(panel);
                panel.setLayout(null);
                                                
        JLabel lblNewLabel = new JLabel("EXPRESSION CONVERTER");
        lblNewLabel.setForeground(new Color(255, 255, 255));
        lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 18));
        lblNewLabel.setBounds(176, 10, 269, 24);
        panel.add(lblNewLabel);                
                                                                        
        JPanel panel_1 = new JPanel();
        panel_1.setBackground(new Color(189, 207, 213));
        panel_1.setBounds(0, 34, 592, 341);
        panelBotones.add(panel_1);
        panel_1.setLayout(null);
                                                                        
        // ======= TOP PANEL =======
        JPanel panelSuperior = new JPanel(new BorderLayout(5, 5));
        panelSuperior.setBackground(new Color(168, 189, 206));
        panelSuperior.setBounds(10, 20, 560, 46);
        panel_1.add(panelSuperior);
        panelSuperior.setBorder(BorderFactory.createTitledBorder("Expresión Infija"));
                                                                                
        txtInfija = new JTextField();
        panelSuperior.add(txtInfija, BorderLayout.CENTER);
        btnPostfija = new JButton("Convert to postfix");
        btnPostfija.setFont(new Font("Tahoma", Font.BOLD, 10));
        btnPostfija.setBackground(new Color(177, 211, 216));
        btnPostfija.setBounds(20, 77, 140, 23);
        panel_1.add(btnPostfija);
        btnEvaluar = new JButton("Evaluate postfix");
        btnEvaluar.setFont(new Font("Tahoma", Font.BOLD, 10));
        btnEvaluar.setBounds(227, 77, 140, 23);
        panel_1.add(btnEvaluar);
        btnPrefija = new JButton("Convert profix");
        btnPrefija.setFont(new Font("Tahoma", Font.BOLD, 10));
        btnPrefija.setBounds(415, 77, 155, 23);
        panel_1.add(btnPrefija);
                                                                                                
        // ======= RESULTS PANEL =======
        JPanel panelResultado = new JPanel();
        panelResultado.setBackground(new Color(147, 177, 200));
        panelResultado.setBounds(20, 133, 550, 86);
        panel_1.add(panelResultado);
        panelResultado.setBorder(BorderFactory.createTitledBorder("Results / Steps"));
        panelResultado.setLayout(null);
        JScrollPane scroll = new JScrollPane();
        scroll.setBounds(6, 15, 538, 2);
        panelResultado.add(scroll);
        
        txtResultado = new JTextArea();
        txtResultado.setBounds(8, 15, 536, 57);
        panelResultado.add(txtResultado);
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Consoles", Font.BOLD, 14));
        btnPrefija.addActionListener(e -> convertirAPrefija());
        btnEvaluar.addActionListener(e -> evaluarPostfija());

        // ======= EVENTS =======
        btnPostfija.addActionListener(e -> convertirAPostfija());

        setVisible(true);
    }

    // ---------- METHODS OF ACTION ----------
    private void convertirAPostfija() {
        String infija = txtInfija.getText().replaceAll("\\s+", "");
        if (infija.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an infix expression.");
            return;
        }
        try {
            String posfija = ExprePostfija.infijaAPosfija(infija);
            txtResultado.setText("Postfix Expression: " + posfija + "\n");
        } catch (Exception ex) {
            txtResultado.setText("Error: " + ex.getMessage());
        }
    }

    private void evaluarPostfija() {
        String infija = txtInfija.getText().replaceAll("\\s+", "");
        if (infija.isEmpty()) {
            JOptionPane.showMessageDialog(this, "First, enter an expression to evaluate.");
            return;
        }
        try {
            String posfija = ExprePostfija.infijaAPosfija(infija);
            double resultado = ExprePostfija.evaluarPosfija(posfija);

            StringBuilder pasos = new StringBuilder();
            pasos.append("Postfix Expression: ").append(posfija).append("\n");
            pasos.append("Bottom line: ").append(resultado).append("\n");

            txtResultado.setText(pasos.toString());
        } catch (Exception ex) {
            txtResultado.setText("Error: " + ex.getMessage());
        }
    }

    // ------- Convert to prefix -------
    private void convertirAPrefija() {
        String infija = txtInfija.getText().replaceAll("\\s+", "");
        if (infija.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter an infix expression.");
            return;
        }
        try {
            String prefija = ExprePostfija.infijaAPrefija(infija);
            txtResultado.setText("Prefix Expression: " + prefija + "\n");
        } catch (Exception ex) {
            txtResultado.setText("Error: " + ex.getMessage());
        }
    }
    // ---------- MAIN ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal());
    }
}
