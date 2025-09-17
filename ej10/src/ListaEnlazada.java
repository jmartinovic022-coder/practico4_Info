public class ListaEnlazada {
    private Nodo head;
    private int size;

    public ListaEnlazada() {
        this.head = null;
        this.size = 0;
    }

    public void agregarAlumno(Alumno dato) {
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

    public boolean eliminarAlumno(int legajo) {
        if (head == null) {
            return false;
        }
        if (head.getDato().getLegajo() == legajo) {
            head = head.getNext();
            size--;
            return true;
        }
        Nodo actual = head;
        while (actual.getNext() != null && actual.getNext().getDato().getLegajo() != legajo) {
            actual = actual.getNext();
        }
        if (actual.getNext() != null) {
            actual.setNext(actual.getNext().getNext());
            size--;
            return true;
        }
        return false;
    }

    public Alumno buscarAlumno(int legajo) {
        Nodo actual = head;
        while (actual != null) {
            if (actual.getDato().getLegajo() == legajo) {
                return actual.getDato();
            }
            actual = actual.getNext();
        }
        return null;
    }

    public int getSize() {
        return size;
    }

    public void imprimirLista() {
        Nodo actual=head;
        while(actual!=null){
            System.out.println(actual.getDato()+" -> ");
            actual=actual.getNext();
        }
        System.out.println("null");
    }
}
