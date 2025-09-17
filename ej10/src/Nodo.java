public class Nodo {
    private Alumno dato;
    private Nodo next;

    public Nodo(Alumno dato) {
        this.dato = dato;
        this.next = null;
    }

    public Alumno getDato() {
        return dato;
    }

    public Nodo getNext() {
        return next;
    }

    public void setNext(Nodo next) {
        this.next = next;
    }
}
