public class App {
    public static void main(String[] args) throws Exception {
        ListaEnlazada lista = new ListaEnlazada();
        lista.agregar(10);
        lista.agregar(20);
        lista.agregar(30);
        lista.imprimir(); // Output: 10 -> 20 -> 30 -> null
        System.out.println("Tamaño de la lista: " + lista.getSize());
        lista.eliminar(20);
        lista.imprimir(); // Output: 10 -> 30 -> null

        System.out.println("Tamaño de la lista: " + lista.getSize());
    }
}
