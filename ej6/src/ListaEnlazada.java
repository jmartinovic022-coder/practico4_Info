public class ListaEnlazada {
    private Nodo head;
    private int size;

    public ListaEnlazada() {
        this.head = null;
        this.size = 0;
    }

    public void agregar(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        if (head == null) {
            head = nuevoNodo;
        } else {
            Nodo actual = head;
            while (actual.getNext() != null) {
                actual = actual.getNext();
            }
            actual.setNext(nuevoNodo);
        }
        size++;
    }

    public boolean eliminar(int dato) {
        if (head == null) {
            return false;
        }
        if (head.getDato() == dato) {
            head = head.getNext();
            size--;
            return true;
        }
        Nodo actual = head;
        while (actual.getNext() != null && actual.getNext().getDato() != dato) {
            actual = actual.getNext();
        }
        if (actual.getNext() != null) {
            actual.setNext(actual.getNext().getNext());
            size--;
            return true;
        }
        return false;
    }

    public int getSize() {
        return size;
    }

    public void imprimir() {
        Nodo actual = head;
        while (actual != null) {
            System.out.print(actual.getDato() + " -> ");
            actual = actual.getNext();
        }
        System.out.println("null");
    }
}
