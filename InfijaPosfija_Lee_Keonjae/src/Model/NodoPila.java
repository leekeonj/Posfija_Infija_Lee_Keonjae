package Model;

public class NodoPila {
	private Object elemento;
	NodoPila siguiente;

	// CONSTRUCTOR
	public NodoPila(Object x) {
		elemento = x;
		siguiente = null;
	}

	public NodoPila(Object elemento, NodoPila siguiente) {
		super();
		this.elemento = elemento;
		this.siguiente = siguiente;
	}

	// GETTER SETER
	public Object getElemento() {
		return elemento;
	}

	public void setElemento(Object elemento) {
		this.elemento = elemento;
	}

	public NodoPila getSiguiente() {
		return siguiente;
	}

	public void setSiguiente(NodoPila siguiente) {
		this.siguiente = siguiente;
	}

}