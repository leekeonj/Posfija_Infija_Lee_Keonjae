package Model;

import java.util.Stack;

public class ExprePostfija {

    // infix → postfix method
    public static String infijaAPosfija(String infija) {
        StringBuilder salida = new StringBuilder();
        Stack<Character> pila = new Stack<>();

        for (int i = 0; i < infija.length(); i++) {
            char c = infija.charAt(i);

            if (Character.isLetterOrDigit(c)) {
                salida.append(c);
            } else if (c == '(') {
                pila.push(c);
            } else if (c == ')') {
                while (!pila.isEmpty() && pila.peek() != '(') {
                    salida.append(pila.pop());
                }
                pila.pop();
            } else {
                while (!pila.isEmpty() && prioridad(c) <= prioridad(pila.peek())) {
                    salida.append(pila.pop());
                }
                pila.push(c);
            }
        }

        while (!pila.isEmpty()) {
            salida.append(pila.pop());
        }

        return salida.toString();
    }
    // Evaluate postfix expression
    public static double evaluarPosfija(String posfija) {
        Stack<Double> pila = new Stack<>();

        for (int i = 0; i < posfija.length(); i++) {
            char c = posfija.charAt(i);
            if (Character.isDigit(c)) {
                pila.push((double) (c - '0'));
            } else {
                double b = pila.pop();
                double a = pila.pop();
                switch (c) {
                    case '+': pila.push(a + b); break;
                    case '-': pila.push(a - b); break;
                    case '*': pila.push(a * b); break;
                    case '/': pila.push(a / b); break;
                }
            }
        }
        return pila.pop();
    }
    // convert infix → prefix
    public static String infijaAPrefija(String infija) {
        // Step 1: Reverse the chain
        String invertida = new StringBuilder(infija).reverse().toString();
        StringBuilder nuevaInfija = new StringBuilder();

        for (int i = 0; i < invertida.length(); i++) {
            char c = invertida.charAt(i);
            if (c == '(')
                nuevaInfija.append(')');
            else if (c == ')')
                nuevaInfija.append('(');
            else
                nuevaInfija.append(c);
        }
        // Step 3: Convert the new infix to a postfix
        String posfija = infijaAPosfija(nuevaInfija.toString());
        // Step 4: Invert the postfix result
        return new StringBuilder(posfija).reverse().toString();
    }

    private static int prioridad(char operador) {
        switch (operador) {
            case '+':
            case '-': return 1;
            case '*':
            case '/': return 2;
            case '^': return 3;
        }
        return -1;
    }
}
