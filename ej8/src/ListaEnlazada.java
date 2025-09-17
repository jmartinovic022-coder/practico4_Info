public class ListaEnlazada {
    private Nodo head;

    public ListaEnlazada(){
        this.head=null;
    }

    public void push (int dato){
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

    public void pop(){
        if(head==null){
            System.out.println("La lista esta vacia");
        }else if(head.getNext()==null){
            head=null;
        }else{
            Nodo temp = head;
            while(temp.getNext().getNext()!=null){
                temp=temp.getNext();
            }
            temp.setNext(null);
        }
    }

    public void printList(){
        if(head==null){
            System.out.println("La lista esta vacia");
        }else{
            Nodo temp = head;
            while(temp!=null){
                System.out.print(temp.getDato()+" -> ");
                temp=temp.getNext();
            }
            System.out.println("null");
        }
    }

    public void insertarEn(int pos, int dato){
        Nodo newNode = new Nodo(dato);
        if(pos==0){
            newNode.setNext(head);
            head=newNode;
        }else{
            Nodo temp = head;
            for(int i=1; i<pos; i++){
                if(temp==null){
                    System.out.println("\nPosición fuera de rango\n");
                    return;
                }
                temp=temp.getNext();
            }
            if(temp==null){
                System.out.println("\nPosición fuera de rango\n");
                return;
            }
            
            newNode.setNext(temp.getNext());
            temp.setNext(newNode);

        }
    }
}
