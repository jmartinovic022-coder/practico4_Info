public class App {
    public static void main(String[] args) throws Exception {
        
        ListaEnlazada lista = new ListaEnlazada();
        lista.insertarFinal(10);
        lista.insertarFinal(20);
        lista.insertarFinal(30);
        lista.insertarFinal(40);
        lista.mostrarLista();
        lista.eliminar(60);
        lista.eliminar(30);
        lista.mostrarLista();
    }
}
