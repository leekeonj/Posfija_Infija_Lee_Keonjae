package Controller;

import Model.ExprePostfija;
import View.VentanaPrincipal;
import javax.swing.*;

public class ControladorVentana {
	private VentanaPrincipal vista;

    public ControladorVentana(VentanaPrincipal vista) {
        this.vista = vista;
        inicializarControl();
    }

    private void inicializarControl() {
        // Asignar los listeners a los botones
        vista.getBtnPostfija().addActionListener(e -> convertirAPostfija());
        vista.getBtnEvaluar().addActionListener(e -> evaluarPostfija());
        vista.getBtnPrefija().addActionListener(e -> convertirAPrefija());
    }

    // ---------- MÉTODOS DE ACCIÓN ----------
    private void convertirAPostfija() {
        String infija = vista.getTxtInfija().getText().replaceAll("\\s+", "");
        if (infija.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor, ingrese una expresión infija.");
            return;
        }
        try {
            String posfija = ExprePostfija.infijaAPosfija(infija);
            vista.getTxtResultado().setText("Expresión Postfija: " + posfija + "\n");
        } catch (Exception ex) {
            vista.getTxtResultado().setText("Error: " + ex.getMessage());
        }
    }

    private void evaluarPostfija() {
        String infija = vista.getTxtInfija().getText().replaceAll("\\s+", "");
        if (infija.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Ingrese primero una expresión para evaluar.");
            return;
        }
        try {
            String posfija = ExprePostfija.infijaAPosfija(infija);
            double resultado = ExprePostfija.evaluarPosfija(posfija);

            StringBuilder pasos = new StringBuilder();
            pasos.append("Expresión Postfija: ").append(posfija).append("\n");
            pasos.append("Resultado final: ").append(resultado).append("\n");

            vista.getTxtResultado().setText(pasos.toString());
        } catch (Exception ex) {
            vista.getTxtResultado().setText("Error: " + ex.getMessage());
        }
    }

    private void convertirAPrefija() {
        String infija = vista.getTxtInfija().getText().replaceAll("\\s+", "");
        if (infija.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "Por favor, ingrese una expresión infija.");
            return;
        }
        try {
            String prefija = ExprePostfija.infijaAPrefija(infija);
            vista.getTxtResultado().setText("Expresión Prefija: " + prefija + "\n");
        } catch (Exception ex) {
            vista.getTxtResultado().setText("Error: " + ex.getMessage());
        }
    }

    // ---------- MAIN DE EJEMPLO ----------
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPrincipal vista = new VentanaPrincipal();
            new ControladorVentana(vista);
        });
    }
}
