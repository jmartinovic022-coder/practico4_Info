public class App {
    public static void main(String[] args) throws Exception {
        ListaEnlazada lista = new ListaEnlazada();
        lista.push(1);
        lista.push(2);
        lista.push(4);
        lista.printList();
        lista.insertarEn(2, 3);
        lista.printList();
        lista.insertarEn(0, 7);
        lista.printList();
    }
}
