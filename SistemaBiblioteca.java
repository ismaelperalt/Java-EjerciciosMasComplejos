
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Libro {
    private Integer id;
    private String titulo;
    private String autor;
    private String estado;

    public Libro(Integer id, String titulo, String autor, String estado) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.estado = estado;
    }

    public Integer getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {

        return "Libro [" + id
                + " Titulo: " + titulo
                + " Autor: " + autor
                + " Estado: " + estado + " ]";

    }

}

/*
 * Clase Libro con id, titulo, autor y estado (disponible, prestado).
 * 
 * Clase Biblioteca que:
 * 
 * Agregue libros.
 * 
 * Permita prestar y devolver libros.
 * 
 * Busque libros por autor.
 * 
 * Muestre todos los libros disponibles.
 */

class ServiceLibro {

    List<Libro> listaLibros = new ArrayList<>();

    // creando un libro en la lista
    public void crearLibros(Libro libro) {
        listaLibros.add(libro);
    }

    // * Permita prestar y devolver libros.
    public void prestarLibro(String titulo, String pd) {

        for (Libro libro : listaLibros) {

            if (libro.getTitulo().equalsIgnoreCase(titulo)) {

                if (pd.equalsIgnoreCase("pedir")) {

                    if (libro.getEstado().equalsIgnoreCase("Disponible")) {

                        libro.setEstado("prestado");
                        System.out.println("libro prestado con exito : " + libro.getTitulo());

                    } else {
                        System.out.println("Nose pudo realizar el prestamo");

                    }

                }

                if (pd.equalsIgnoreCase("devolver")) {
                    if (libro.getEstado().equalsIgnoreCase("prestado")) {
                        libro.setEstado("disponible");
                        System.out.println("libro devuelto: " + libro.getTitulo());
                    } else {
                        System.out.println("Nose pudo devolver el libro");

                    }

                }

            }

        }
    }

    // mostrar

    public void mostrar() {

        if (listaLibros.isEmpty()) {
            System.out.println("no existen libros");
        } else {
            for (Libro libro : listaLibros) {
                System.out.println(libro);

            }
        }

    }

    public void librosDiponibles() {

        if (listaLibros.isEmpty()) {
            System.out.println("no existen libros");
        } else {
            for (Libro libro : listaLibros) {

                if (libro.getEstado().equalsIgnoreCase("disponible")) {
                    System.out.println(libro);
                }
                

            }
        }
    }

    // buscar libro por autor

    public List<Libro> buscarLibro(String autor) {

        return listaLibros.stream()
                .filter(r -> r.getAutor().equalsIgnoreCase(autor))
                .collect(Collectors.toList());
    }

}

public class SistemaBiblioteca {
    public static void main(String[] args) {

        ServiceLibro gestor1 = new ServiceLibro();

        gestor1.crearLibros(new Libro(1, "Doraimon", "ismael", "disponible"));
        gestor1.crearLibros(new Libro(4, "Samon", "ismael", "disponible"));
        gestor1.crearLibros(new Libro(2, "Dorami", "lili", "prestado"));

        System.out.println("------------------Datos Originales-----------------");
        gestor1.mostrar();

        gestor1.prestarLibro("Doraimon", "pedir");
        gestor1.prestarLibro("Dorami", "devolver");
        System.out.println("------------------Datos Modificados-----------------");
        gestor1.mostrar();

        System.out.println("-------------Buscar Libros de Autor----------------------");

        List<Libro> resultadoA = gestor1.buscarLibro("ismael");

        Map<String, List<String>> autorLibro = resultadoA.stream()
                .collect(Collectors.groupingBy(
                        Libro::getAutor,
                        Collectors.mapping(Libro::getTitulo, Collectors.toList())));

        autorLibro.forEach((autor, titulo) -> {
            System.out.println("Autor: " + autor);

            titulo.forEach(t -> System.out.println("- " + t));

        });

        System.out.println("-------------Libros disponibles----------------------");
        //gestor1.mostrar();
        gestor1.librosDiponibles();

    }

}
