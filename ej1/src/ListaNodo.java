public class ListaNodo {
    private Nodo cabeza;

    public ListaNodo() {
        this.cabeza = null;
    }

    public void agregarAlFinal(int dato) {
        Nodo newNode = new Nodo(dato);
        if(cabeza==null){
            cabeza=newNode;
        }else{
            Nodo temp = cabeza;
            while(temp.siguiente!=null){
                temp=temp.siguiente;
            }
            temp.siguiente=newNode;
        }
    }

    public void imprimirLista() {
        Nodo actual = cabeza;
        while (actual != null) {
            System.out.print(actual.getDato() + " -> ");
            actual = actual.siguiente;
        }
        System.out.println("null");
    }
}
