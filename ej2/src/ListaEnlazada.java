public class ListaEnlazada {
    private Nodo head;

    public ListaEnlazada(){
        this.head=null;
    }

    public void agregarAlFinal(int dato){
        Nodo newNode = new Nodo(dato);      
        if(head==null){
            head=newNode;
        }else{
            Nodo temp= head;
            while(temp.next!=null){
                temp=temp.next;
            }
            temp.next=newNode;
        }
    }

    public void imprimirLista(){
        Nodo temp=head;
        while(temp!=null){
            System.out.print(temp.getDato()+" -> ");
            temp=temp.next;
        }
        System.out.println("null");
    }

    public void agregarAlInicio(int dato){
        Nodo newNode = new Nodo(dato);
        if(head==null){
            head=newNode;
        }else{
            newNode.next=head;
            head=newNode;
        }
    }
}
