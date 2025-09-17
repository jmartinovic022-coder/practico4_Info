public class ListaEnlazada {
    private Nodo head;


    public ListaEnlazada(){
        head=null;
    }

    public void insertarFinal(int dato){
        Nodo newNode = new Nodo(dato);
        if(head==null){
            head=newNode;
        }else{
            Nodo temp = head;
            while(temp.getNext()!=null){
                temp=temp.getNext();
            }
            temp.setNext(newNode);
        }
    }

    public void mostrarLista(){
        Nodo temp = head;
        while(temp!=null){
            System.out.print(temp.getDato()+" -> ");
            temp=temp.getNext();
        }
        System.out.println("null");
    }

    public void eliminar(int dato){
        Nodo temp = head.getNext();
        Nodo prev = head;
        if(head.getDato()==dato){
            head=head.getNext();
            System.out.println("\nNodo eliminado correctamente!");
            return;
        }
        while(temp!=null){
            if(temp.getDato()==dato){
                prev.setNext(temp.getNext());
                temp.setNext(null);
                System.out.println("\nNodo eliminado correctamente!");
                return;
            }
            temp=temp.getNext();
            prev=prev.getNext();
        }
        System.out.println("\nNo se encontro ningun nodo con ese dato");
    }
}
