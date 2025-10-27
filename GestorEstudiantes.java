
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

class Estudiante {

    private Integer id;
    private String nombre;
    private Integer edad;
    private Integer notaFinal;

    public Estudiante(Integer id, String nombre, Integer edad, Integer notaFinal) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
        this.notaFinal = notaFinal;
    }

    public Integer getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Integer getEdad() {
        return edad;
    }

    public Integer getNotaFinal() {
        return notaFinal;
    }

    @Override
    public String toString() {

        return " " + id +
                " " + nombre +
                " " + edad +
                " " + notaFinal;
    }

}

class ServiceEstudiante {

    List<Estudiante> estudianteLista = new ArrayList<>();

    public void crearEstudiante(Estudiante estudiante) {

        estudianteLista.add(estudiante);

    }

    // Buscar estudiantes con nota mayor a un valor.
    public List<Estudiante> buscarEstu(int nota) {
        if (estudianteLista == null) {
            return new ArrayList<>();
        }
        

        return estudianteLista.stream()
                .filter(r -> r.getNotaFinal() >= nota)
                .sorted(Comparator.comparingInt(Estudiante::getNotaFinal).reversed())
                .collect(Collectors.toList());
                }

    // Muestre los estudiantes ordenados por nota de mayor a menor.

    public List<Estudiante> ordenar() {
        return estudianteLista.stream()
                .sorted(Comparator.comparingInt(Estudiante::getNotaFinal).reversed())
                .collect(Collectors.toList());
    }

}

public class GestorEstudiantes {

    public static void main(String[] args) {

        ServiceEstudiante gestor = new ServiceEstudiante();

        //Creando Estudiantes con datos 

        gestor.crearEstudiante(new Estudiante(1, "Ismael", 27, 70));
        gestor.crearEstudiante(new Estudiante(2, "Lusy", 26, 90));
        gestor.crearEstudiante(new Estudiante(3, "Juan", 25, 68));
        gestor.crearEstudiante(new Estudiante(4, "Liliana", 23, 87));

        
        //Buscando Estudiantes en base a una nota
        List<Estudiante> aprovados = gestor.buscarEstu(70);
        aprovados.forEach(e -> System.out.println(e.getNombre() + " -> " + e.getNotaFinal()));

        //Ordenando Estudiantes

        //List<Estudiante> ordenados= gestor.ordenar();
        //ordenados.forEach(r-> System.out.println("Ordendados " + r.getNotaFinal()));



    }
}