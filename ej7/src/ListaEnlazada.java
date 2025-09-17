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

    public void invertir(){
        Nodo temp = head;
        Nodo temp2= head;
        Nodo temp3;
        if(head==null || head.getNext()==null){
            return;
        }
        while (temp2.getNext()!=null) {
            temp2=temp2.getNext();
        }

        temp3=temp2;

        while(temp2!=head){
            temp=head;
            while(temp.getNext()!=temp2){
                temp= temp.getNext();
            }
            temp2.setNext(temp);
            temp2=temp2.getNext();
        }
        temp2.setNext(null);
        head=temp3;
    }
}
