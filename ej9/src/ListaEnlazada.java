public class ListaEnlazada {
    private Nodo head;
    private int size;

    public ListaEnlazada() {
        this.head = null;
        this.size = 0;
    }

    public void add(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        if (head == null) {
            head = nuevoNodo;
        } else {
            Nodo current = head;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(nuevoNodo);
        }
        size++;
    }

    public void remove(int dato) {
        if (head == null) return;

        if (head.getDato() == dato) {
            head = head.getNext();
            size--;
            return;
        }

        Nodo current = head;
        while (current.getNext() != null && current.getNext().getDato() != dato) {
            current = current.getNext();
        }

        if (current.getNext() != null) {
            current.setNext(current.getNext().getNext());
            size--;
        }
    }

    public boolean contains(int dato) {
        Nodo current = head;
        while (current != null) {
            if (current.getDato() == dato) {
                return true;
            }
            current = current.getNext();
        }
        return false;
    }

    public int getSize() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void printList() {
        Nodo current = head;
        while (current != null) {
            System.out.print(current.getDato() + " -> ");
            current = current.getNext();
        }
        System.out.println("null");
    }

    private void removerDe(int pos){
        if(isEmpty()){
            System.out.println("\nLa lista esta vacia");
            return;
        }
        if(pos == 0){
            head=head.getNext();
        }else{
            Nodo temp = head;
            for(int i=1; i<pos; i++){
                if(temp==null){
                    System.out.println("Posición fuera de rango");
                    return;
                }
                temp=temp.getNext();
            }
            if(temp==null){
                System.out.println("Posición fuera de rango");
                return;
            }
            
            temp.setNext(temp.getNext().getNext());
        }

    }

    public void eliminarDuplicados(){
        Nodo temp=head;
        
        while(temp!=null){
            
            Nodo temp2=head;
            int aux=0;
            int i=0;
            while(temp2!=null){
                if(temp2.getDato()==temp.getDato()){
                    aux=aux+1;
                }
                if(aux>1 && temp2.getDato()==temp.getDato()){
                    removerDe(i);
                }
                temp2=temp2.getNext();
                i++;
            }
            temp=temp.getNext();
            
        }
    }
}
