public class App {
    public static void main(String[] args) throws Exception {
        ListaEnlazada lista = new ListaEnlazada();
        lista.agregarAlInicio(5);
        lista.agregarAlInicio(10);
        lista.agregarAlInicio(15);
        lista.imprimirLista();
    }
}
