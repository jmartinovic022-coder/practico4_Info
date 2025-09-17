import java.util.*;

public class App {
    public static void main(String[] args) throws Exception {
        ListaEnlazada lista = new ListaEnlazada();
        Scanner sc = new Scanner(System.in);
        char opc;
        lista.insertarFinal(5);
        lista.insertarFinal(15);
        lista.insertarFinal(25);
        lista.insertarFinal(35);
        
        do{
            lista.imprimirLista();
            System.out.println("1-Buscar elemento");
            System.out.println("2-Salir");
            opc=sc.nextLine().charAt(0);
            if(opc=='1'){
                System.out.println("Ingrese el elemento a buscar: ");
                int dato = Integer.parseInt(sc.nextLine());
                if(lista.buscar(dato)){
                    System.out.println("Elemento "+dato+" encontrado en la lista");
                    System.out.println(lista.buscar(dato));
                }else{
                    System.out.println("Elemento "+dato+" no encontrado en la lista");
                    System.out.println(lista.buscar(dato));
                }
            }else if(opc!='2'){
                System.out.println("Opcion no valida");
            }
        }while(opc!='2');
        sc.close();
        System.out.println("Fin del programa");
    }
}
