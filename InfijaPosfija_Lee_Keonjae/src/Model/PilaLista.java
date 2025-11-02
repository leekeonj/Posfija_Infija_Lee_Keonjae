package Model;

public class PilaLista {
	private NodoPila cima;

	public PilaLista() {
		cima = null;
	}
	// OPERATIONS
	// INSERT AN ELEMENT INTO THE STACK
	public void pushPila(Object elemento) {
		NodoPila nuevo;
		nuevo = new NodoPila(elemento);
		nuevo.setSiguiente(cima);
		cima = nuevo;
	}
	// CHECK THE BATTERY STATUS
	public boolean pilaVacia() {
		return cima == null;
	}
	// METHOD THAT REMOVES THE ELEMENT ABOVE (POP)
	public Object popPila() throws Exception {
		if (pilaVacia())
			throw new Exception("Pila vacía, no se puede extraer.");
		Object aux = cima.getElemento();
		cima = cima.getSiguiente();
		return aux;
	}
	// METHOD THAT RETURNS THE NODE AT THE TOP
	public NodoPila cimaPila() {
		NodoPila aux = cima;
		if (!pilaVacia()) {
			aux = cima;
		}
		return aux;
	}
	// METHOD THAT EMPTY THE STACK
	public void limpiarPila() {
		NodoPila t;
		while (!pilaVacia()) {
			t = cima;
			cima = cima.getSiguiente();
			t.siguiente = null;
		}
	}
}