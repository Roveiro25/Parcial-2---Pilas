import java.util.Scanner;
import java.util.Stack;

public class Metodos{

      public int validarEntero(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Por favor digite un numero");
            sc.nextLine();
        }
        return sc.nextInt();
    }

    // VISITAR PAGINA 
    public Stack<Obj> LLenarPila(Stack<Obj> p, Scanner sc) {

        boolean preguntar = true;

        while (preguntar) {

            Obj o = new Obj();

            System.out.println("Digite la URL:");
            String url = sc.nextLine();
            o.setUrl(url);

            System.out.println("Digite el titulo:");
            String titulo = sc.nextLine();
            o.setTitulo(titulo);

            p.push(o);

            System.out.println("¿Desea continuar? 1) SI  2) NO");
            int opt = validarEntero(sc);
            sc.nextLine();

            if (opt == 2) {
                preguntar = false;
            }
        }

        return p;
    }

    // MOSTRAR HISTORIAL
    public void MostrarPila(Stack<Obj> p) {

        if (p.isEmpty()) {
            System.out.println("Historial vacio");
            return;
        }

        System.out.println("===== HISTORIAL =====");

        for (int i = 0; i < p.size(); i++) {
            p.get(i).mostrar();
        }
    }

    // MODIFICAR
    public Stack<Obj> ModificarPila(Stack<Obj> p, String url, Scanner sc) {

        boolean encontrado = false;

        for (int i = 0; i < p.size(); i++) {
            if (p.get(i).getUrl().equalsIgnoreCase(url)) {

                System.out.println("Digite nuevo titulo:");
                String nuevo = sc.nextLine();
                p.get(i).setTitulo(nuevo);

                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("No se encontro la pagina");
        }

        return p;
    }

    // ELIMINAR
    public Stack<Obj> EliminarPila(Stack<Obj> p, String url) {

        boolean eliminado = false;

        for (int i = 0; i < p.size(); i++) {
            if (p.get(i).getUrl().equalsIgnoreCase(url)) {
                p.remove(i);
                i--;
                eliminado = true;
            }
        }

        if (!eliminado) {
            System.out.println("No se encontro la pagina");
        }

        return p;
    }

    // RETROCEDER (POP)
    public Stack<Obj> Retroceder(Stack<Obj> p) {

        Stack<Obj> aux = new Stack<>();

        if (p.isEmpty()) {
            System.out.println("No hay paginas para retroceder");
            return p;
        }

        aux.push(p.pop());

        if (!p.isEmpty()) {
            System.out.println("Pagina actual:");
            p.peek().mostrar();
            p.push(aux.pop());
            
        } else {
            System.out.println("No hay pagina anterior");
        }

        return p;
    }

    // PAGINA ACTUAL (PEEK)
    public void PaginaActual(Stack<Obj> p) {

        if (p.isEmpty()) {
            System.out.println("No hay pagina actual");
        } else {
            System.out.println("Pagina actual:");
            p.peek().mostrar();
        }
    }
}