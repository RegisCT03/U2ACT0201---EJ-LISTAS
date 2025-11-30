class Tarea {
    String descripcion;
    String prioridad;

    public Tarea(String descripcion, String prioridad) {
        this.descripcion = descripcion;
        this.prioridad = prioridad;
    }

    @Override
    public String toString() {
        return "[Prioridad: " + prioridad.toUpperCase() + "] " + descripcion;
    }
}

class NodoTarea {
    Tarea tarea;
    NodoTarea siguiente;

    public NodoTarea(Tarea tarea) {
        this.tarea = tarea;
        this.siguiente = null;
    }
}

public class ListaTareas {
    private NodoTarea cabeza;
    private int valorPrioridad(String p) {
        if (p.equalsIgnoreCase("alta")) return 3;
        if (p.equalsIgnoreCase("media")) return 2;
        return 1; // baja
    }

    // Reto Adicional
    public void agregarTareaOrdenada(String desc, String prio) {
        Tarea nuevaTarea = new Tarea(desc, prio);
        NodoTarea nuevoNodo = new NodoTarea(nuevaTarea);
        int prioValor = valorPrioridad(prio);

        if (cabeza == null || prioValor > valorPrioridad(cabeza.tarea.prioridad)) {
            nuevoNodo.siguiente = cabeza;
            cabeza = nuevoNodo;
        } else {
            NodoTarea actual = cabeza;
            while (actual.siguiente != null &&
                    valorPrioridad(actual.siguiente.tarea.prioridad) >= prioValor) {
                actual = actual.siguiente;
            }
            nuevoNodo.siguiente = actual.siguiente;
            actual.siguiente = nuevoNodo;
        }
        System.out.println(">>> Tarea agregada: " + nuevaTarea.descripcion);
    }

    // Marcar como completada
    public void marcarCompletada(String descBuscar) {
        if (cabeza == null) return;

        if (cabeza.tarea.descripcion.equalsIgnoreCase(descBuscar)) {
            System.out.println(">>> Completada: " + cabeza.tarea.descripcion);
            cabeza = cabeza.siguiente;
            return;
        }

        NodoTarea actual = cabeza;
        while (actual.siguiente != null &&
                !actual.siguiente.tarea.descripcion.equalsIgnoreCase(descBuscar)) {
            actual = actual.siguiente;
        }

        if (actual.siguiente != null) {
            System.out.println(">>> Completada: " + actual.siguiente.tarea.descripcion);
            actual.siguiente = actual.siguiente.siguiente;
        } else {
            System.out.println(">>> No encontrada: " + descBuscar);
        }
    }

    public void mostrarTareas() {
        System.out.println("\n--- Tareas Pendientes (Ordenada) ---");
        NodoTarea actual = cabeza;
        while (actual != null) {
            System.out.println(actual.tarea);
            actual = actual.siguiente;
        }
        System.out.println("------------------------------------");
    }
}