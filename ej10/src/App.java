public class App {
    public static void main(String[] args) throws Exception {
        ListaEnlazada lista = new ListaEnlazada();

        Alumno alumno1 = new Alumno("Juan Perez", 123);
        Alumno alumno2 = new Alumno("Maria Gomez", 456);
        Alumno alumno3 = new Alumno("Carlos Lopez", 789);

        lista.agregarAlumno(alumno1);
        lista.agregarAlumno(alumno2);
        lista.agregarAlumno(alumno3);

        System.out.println("Lista de Alumnos:");
        lista.imprimirLista();
        System.out.println("\n");

        System.out.println("Buscar Alumno con legajo 456:");
        Alumno buscado = lista.buscarAlumno(456);
        System.out.println(buscado != null ? buscado : "No encontrado");
        System.out.println("\n");

        System.out.println("Eliminar Alumno con legajo 123:");
        boolean eliminado = lista.eliminarAlumno(123);
        System.out.println(eliminado ? "Eliminado" : "No encontrado");

        System.out.println("\n");
        System.out.println("Lista de Alumnos después de eliminación:");
        lista.imprimirLista();
    }
}
