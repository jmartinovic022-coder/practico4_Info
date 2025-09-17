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
            Nodo temp= head;
            while(temp.getNext()!=null){
                temp=temp.getNext();
            }
            temp.setNext(newNode);;
        }
    }

    public void imprimirLista(){
        Nodo temp = head;
        while(temp!=null){
            System.out.print(temp.getDato()+ " -> ");
            temp=temp.getNext();
        }
        System.out.println("null");
    }

    public boolean buscar(int dato){
        Nodo temp = head;
        while(temp!=null){
            if(temp.getDato()==dato){
                return true;
            }
            temp=temp.getNext();
        }
        return false;
    }

}
