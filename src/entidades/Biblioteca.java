package entidades;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    private String nombre;
    private List<Libro> coleccionLibros;
    private List<Usuario> usuariosRegistrados;

    public Biblioteca(String nombre) {
        this.nombre = nombre;
        this.coleccionLibros = new ArrayList<>();
        this.usuariosRegistrados = new ArrayList<>();
    }

    public void registrarUsuario(Usuario usuario) {
        for (Usuario u : usuariosRegistrados) {
            if (u.getNumeroIdentificacion().equals(usuario.getNumeroIdentificacion())) {
                System.out.println("  El usuario con ID " + usuario.getNumeroIdentificacion() + " ya está registrado.");
                return;
            }
        }
        usuariosRegistrados.add(usuario);
        System.out.println(" Usuario registrado: " + usuario.getNombre() + " (ID: " + usuario.getNumeroIdentificacion() + ")");
    }

    public void agregarLibro(Libro libro) {
        coleccionLibros.add(libro);
        System.out.println(" Libro agregado: \"" + libro.getTitulo() + "\" de " + libro.getAutor());
    }

    public List<Libro> buscarPorTitulo(String titulo) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro libro : coleccionLibros) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    public List<Libro> buscarPorAutor(String autor) {
        List<Libro> resultados = new ArrayList<>();
        for (Libro libro : coleccionLibros) {
            if (libro.getAutor().toLowerCase().contains(autor.toLowerCase())) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    public void mostrarLibrosDisponibles() {
        System.out.println("\n  Libros disponibles en " + nombre + ":");
        boolean hayDisponibles = false;
        for (Libro libro : coleccionLibros) {
            if (libro.isDisponible()) {
                System.out.println(libro);
                hayDisponibles = true;
            }
        }
        if (!hayDisponibles) {
            System.out.println("  (No hay libros disponibles en este momento)");
        }
    }

    public void mostrarTodosLosLibros() {
        System.out.println("\n  Catálogo completo de " + nombre + ":");
        for (Libro libro : coleccionLibros) {
            System.out.println(libro);
        }
    }

    public void mostrarUsuarios() {
        System.out.println("\n  👥 Usuarios registrados en " + nombre + ":");
        for (Usuario usuario : usuariosRegistrados) {
            System.out.println(usuario);
        }
    }

    public Libro obtenerLibroPorIsbn(String isbn) {
        for (Libro libro : coleccionLibros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public Usuario obtenerUsuarioPorId(String id) {
        for (Usuario usuario : usuariosRegistrados) {
            if (usuario.getNumeroIdentificacion().equals(id)) {
                return usuario;
            }
        }
        return null;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
