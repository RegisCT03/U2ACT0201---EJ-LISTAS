// Guarda este archivo como: Main.java

public class Main {
    public static void main(String[] args) {
        System.out.println(" DEMOSTRACIÓN DE EJERCICIOS");
        System.out.println("---------------------------------\n");

        // EJERCICIO 1
        System.out.println("1. LISTA DE TAREAS (Ordenamiento Automático)");
        ListaTareas tareas = new ListaTareas();
        tareas.agregarTareaOrdenada("Lavar ropa", "baja");
        tareas.agregarTareaOrdenada("Examen Final", "alta");
        tareas.agregarTareaOrdenada("Hacer ejercicio", "media");

        tareas.mostrarTareas();

        tareas.marcarCompletada("Examen Final");
        tareas.mostrarTareas();
        System.out.println("\n");

        // EJERCICIO 2
        System.out.println("2. PLAYLIST CIRCULAR");
        PlaylistCircular playlist = new PlaylistCircular();
        playlist.agregarCancion("Song A", "Artist 1");
        playlist.agregarCancion("Song B", "Artist 2");
        playlist.agregarCancion("Song C", "Artist 3");

        playlist.mostrarPlaylist();

        System.out.print("Siguiente: "); playlist.siguiente();
        System.out.print("Siguiente: "); playlist.siguiente();
        System.out.print("Siguiente (Circular): "); playlist.siguiente();
        System.out.print("Anterior (Circular): "); playlist.anterior();

        playlist.eliminarActual();
        playlist.mostrarPlaylist();
        System.out.println("\n");


        // EJERCICIO 3
        System.out.println("3. HISTORIAL WEB");
        HistorialNavegacion historial = new HistorialNavegacion();

        historial.visitar("google.com", "Google");
        historial.visitar("youtube.com", "YouTube");
        historial.visitar("github.com", "GitHub");

        historial.atras(); // Vuelve a YouTube
        historial.atras(); // Vuelve a Google

        System.out.println("--> Visitando nueva página desde Google...");
        historial.visitar("stackoverflow.com", "StackOverflow");

        historial.mostrarHistorial();
    }
}