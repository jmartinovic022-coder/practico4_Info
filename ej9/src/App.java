public class App {
    public static void main(String[] args) throws Exception {
        ListaEnlazada lista = new ListaEnlazada();
        lista.add(1);
        lista.add(2);
        lista.add(2);
        lista.add(3);
        lista.add(1);
        lista.printList();
        lista.eliminarDuplicados();
        lista.printList();
    }
}
