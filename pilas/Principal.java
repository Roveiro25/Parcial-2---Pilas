
import java.util.Scanner;
import java.util.Stack;

public class Principal {

     public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();

        Stack<Obj> pila = new Stack<>();

        boolean seguir = true;

        while (seguir) {

            System.out.println("\n===== NAVEGADOR WEB =====");
            System.out.println("1) Visitar pagina");
            System.out.println("2) Mostrar historial");
            System.out.println("3) Modificar pagina");
            System.out.println("4) Eliminar pagina");
            System.out.println("5) Retroceder");
            System.out.println("6) Pagina actual");
            System.out.println("7) Salir");

            int opt = m.validarEntero(sc);
            sc.nextLine(); // limpiar buffer

            switch (opt) {

                case 1:
                    pila = m.LLenarPila(pila, sc);
                    break;

                case 2:
                    m.MostrarPila(pila);
                    break;

                case 3:
                    if (pila.isEmpty()) {
                        System.out.println("Historial vacio");
                        break;
                    }
                    System.out.println("Digite URL a modificar:");
                    String urlMod = sc.nextLine();
                    pila = m.ModificarPila(pila, urlMod, sc);
                    break;

                case 4:
                    if (pila.isEmpty()) {
                        System.out.println("Historial vacio");
                        break;
                    }
                    System.out.println("Digite URL a eliminar:");
                    String urlElim = sc.nextLine();
                    pila = m.EliminarPila(pila, urlElim);
                    break;

                case 5:
                    pila = m.Retroceder(pila);
                    break;

                case 6:
                    m.PaginaActual(pila);
                    break;

                case 7:
                    System.out.println("Gracias por usar el navegador");
                    seguir = false;
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
        }

        sc.close();
    }
    
}

