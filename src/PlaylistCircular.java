class Cancion {
    String titulo;
    String artista;

    public Cancion(String titulo, String artista) {
        this.titulo = titulo;
        this.artista = artista;
    }
    @Override
    public String toString() { return  titulo + " - " + artista; }
}

class NodoCancion {
    Cancion dato;
    NodoCancion siguiente;
    NodoCancion anterior;
    public NodoCancion(Cancion c) { this.dato = c; }
}

public class PlaylistCircular {
    private NodoCancion cabeza;
    private NodoCancion actual;

    public void agregarCancion(String t, String a) {
        NodoCancion nuevo = new NodoCancion(new Cancion(t, a));
        if (cabeza == null) {
            cabeza = nuevo;
            cabeza.siguiente = cabeza;
            cabeza.anterior = cabeza;
            actual = cabeza;
        } else {
            NodoCancion ultimo = cabeza.anterior;
            nuevo.siguiente = cabeza;
            nuevo.anterior = ultimo;
            cabeza.anterior = nuevo;
            ultimo.siguiente = nuevo;
        }
        System.out.println("Canción agregada: " + t);
    }

    public void siguiente() {
        if (actual != null) {
            actual = actual.siguiente;
            mostrarActual();
        }
    }

    public void anterior() {
        if (actual != null) {
            actual = actual.anterior;
            mostrarActual();
        }
    }

    public void mostrarActual() {
        if (actual != null) {
            System.out.println(">>> REPRODUCIENDO: " + actual.dato);
        }
    }

    public void eliminarActual() {
        if (actual == null) return;
        System.out.println("XXX Eliminando: " + actual.dato.titulo);

        if (actual.siguiente == actual) {
            cabeza = null;
            actual = null;
        } else {
            NodoCancion prev = actual.anterior;
            NodoCancion next = actual.siguiente;
            prev.siguiente = next;
            next.anterior = prev;
            if (actual == cabeza) cabeza = next;
            actual = next;
        }
        mostrarActual();
    }

    public void mostrarPlaylist() {
        System.out.println("\n--- Playlist ---");
        if (cabeza == null) { System.out.println("(Vacía)"); return; }
        NodoCancion temp = cabeza;
        do {
            String prefix = (temp == actual) ? "-> " : "   ";
            System.out.println(prefix + temp.dato);
            temp = temp.siguiente;
        } while (temp != cabeza);
        System.out.println("----------------");
    }
}