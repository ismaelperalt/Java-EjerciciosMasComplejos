import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

class Tarea {

    private Integer id;
    private String nombre;
    private Integer prioridad; // 1= alta 2= media 3= baja
    private String estado; // pendiente, en progreso, finalizado

    public Tarea(Integer id, String nombre, Integer prioridad, String estado) {

        this.id = id;
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.estado = estado;

    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getPrioridad() {
        return prioridad;
    }

    public String getEstado() {
        return estado;
    }

    public void setPriodad(Integer prioridad) {
        this.prioridad = prioridad;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

      @Override
    public String toString() {
        return "Tarea{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", prioridad=" + prioridad +
                ", estado='" + estado + '\'' +
                '}';
    }

}

class GestionarTareas {

    List<Tarea> listaTareas = new ArrayList<>();

    // Agregar una nueva tarea
    public void crearTarea(Tarea tarea) {

        listaTareas.add(tarea);
    }

    // Buscar tareas por estado

    public List<Tarea> buscarEstado(String buscar) {

        return listaTareas.stream()
                .filter(r -> r.getEstado().equalsIgnoreCase(buscar))
                .collect(Collectors.toList());
    }

    public void marcarFinalizada(int id) {

        for (Tarea tarea : listaTareas) {

            if (tarea.getId() == id) {

                tarea.setEstado("Finalizado");
                System.out.println("✔️ Tarea " + tarea.getNombre() + " marcada como finalizada.");
                return;
            }

        }
        System.out.println("❌ No se encontró una tarea con ID " + id);

    }

    public void MostrarPorPriodad(){
        listaTareas.stream()
        .sorted(Comparator.comparingInt(Tarea::getPrioridad))
        .forEach(System.out::println);
    }

}

public class SistemaTareas {
    public static void main(String[] args) {

         GestionarTareas gestor = new GestionarTareas();

        // Agregar algunas tareas
        gestor.crearTarea(new Tarea(1, "Preparar informe", 1, "pendiente"));
        gestor.crearTarea(new Tarea(2, "Revisar código", 2, "en progreso"));
        gestor.crearTarea(new Tarea(3, "Enviar correo", 3, "pendiente"));

        // Buscar tareas pendientes
        System.out.println("\n🔍 Tareas pendientes:");
        gestor.buscarEstado("pendiente").forEach(System.out::println);

        // Marcar una tarea como finalizada
        gestor.marcarFinalizada(2);

        // Mostrar todas las tareas ordenadas por prioridad
        gestor.MostrarPorPriodad();
    }

    

}