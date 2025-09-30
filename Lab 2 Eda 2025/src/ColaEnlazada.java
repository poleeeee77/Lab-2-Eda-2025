public class ColaEnlazada<T> {
    private Nodo<T> inicio;

    public boolean add(T valor) {
        Nodo<T> nuevo = new Nodo<>(valor);
        if (inicio == null) {
            inicio = nuevo;
            return true;
        }
        Nodo<T> p = inicio;
        while (p.getSiguiente() != null) {
            p = p.getSiguiente();
        }
        p.setSiguiente(nuevo);
        return true;
    }

    public T poll() {
        if (inicio == null) {
            throw new java.util.NoSuchElementException("Cola vacía");
        }
        T valor = inicio.getValor();
        inicio = inicio.getSiguiente();
        return valor;
    }

    public T peek() {
        return (inicio == null) ? null : inicio.getValor();
    }

    public boolean isEmpty() {
        return inicio == null;
    }
}
