public class PilaEnlazada<T> {

    private Nodo<T> tope;

    public void push(T valor) {
        tope = new Nodo<>(valor, tope);
    }

    public T pop() {
        if (tope == null) {
            throw new java.util.NoSuchElementException("Pila vacía");
        }
        T valor = tope.getValor();
        tope = tope.getSiguiente();
        return valor;
    }

    public T peek() {
        return (tope == null) ? null : tope.getValor();
    }

    public boolean isEmpty() {
        return tope == null;
    }

    // size() O(n), como en la versión estándar del lab
    public int size() {
        int c = 0;
        Nodo<T> p = tope;
        while (p != null) {
            c++;
            p = p.getSiguiente();
        }
        return c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Pila[tope→base]:\n");
        Nodo<T> p = tope;
        int nivel = size();
        while (p != null) {
            sb.append("  #").append(nivel--).append(" => ").append(p.getValor()).append('\n');
            p = p.getSiguiente();
        }
        return sb.toString();
    }
}
