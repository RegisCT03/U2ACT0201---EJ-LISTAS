import java.util.Date;

class PaginaWeb {
    String url;
    String titulo;
    Date fechaVisita;

    public PaginaWeb(String url, String titulo) {
        this.url = url;
        this.titulo = titulo;
        this.fechaVisita = new Date();
    }
    @Override
    public String toString() { return "[" + titulo + "] (" + url + ")"; }
}

class NodoHistorial {
    PaginaWeb pagina;
    NodoHistorial siguiente;
    NodoHistorial anterior;
    public NodoHistorial(PaginaWeb p) { this.pagina = p; }
}

public class HistorialNavegacion {
    private NodoHistorial cabeza;
    private NodoHistorial actual;
    private int tamano = 0;
    private final int MAX_HISTORIAL = 10;

    public void visitar(String url, String titulo) {
        PaginaWeb nueva = new PaginaWeb(url, titulo);
        NodoHistorial nuevoNodo = new NodoHistorial(nueva);

        // Si navegamos desde el medio, borrar el futuro
        if (actual != null && actual.siguiente != null) {
            actual.siguiente = null;
        }

        if (cabeza == null) {
            cabeza = nuevoNodo;
            actual = nuevoNodo;
        } else {
            actual.siguiente = nuevoNodo;
            nuevoNodo.anterior = actual;
            actual = nuevoNodo;
        }
        tamano++;
        System.out.println("Visitando: " + titulo);

        if (tamano > MAX_HISTORIAL) eliminarMasAntiguo();
    }

    private void eliminarMasAntiguo() {
        if (cabeza != null) {
            cabeza = cabeza.siguiente;
            if (cabeza != null) cabeza.anterior = null;
            tamano--;
        }
    }

    public void atras() {
        if (actual != null && actual.anterior != null) {
            actual = actual.anterior;
            System.out.println("<<< Atrás: " + actual.pagina.titulo);
        } else {
            System.out.println("<<< Tope del historial.");
        }
    }

    public void adelante() {
        if (actual != null && actual.siguiente != null) {
            actual = actual.siguiente;
            System.out.println(">>> Adelante: " + actual.pagina.titulo);
        } else {
            System.out.println(">>> Tope del historial.");
        }
    }

    public void mostrarHistorial() {
        System.out.println("\n--- Historial ---");
        NodoHistorial temp = cabeza;
        while(temp != null) {
            String marcador = (temp == actual) ? " <--- AQUI" : "";
            System.out.println(temp.pagina + marcador);
            temp = temp.siguiente;
        }
        System.out.println("-----------------");
    }
}