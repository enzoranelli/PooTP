package Clases;

import Comparators.AnioComparator;
import Comparators.TituloComparator;

import java.util.*;

public class Biblioteca {

    private List<Libro> libros = new ArrayList<>();

    public Biblioteca(){}

    public void agregarLibro(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el titulo del libro:");
        String titulo = scanner.next();
        System.out.println("Ingrese el autor del libro:");
        String autor = scanner.next();
        System.out.println("Ingrese el año de publicación  del libro:");
        Integer anioPublicacion = Integer.parseInt(scanner.next());
        System.out.println("Ingrese el ISBN del libro:");
        Integer ISBN = Integer.parseInt(scanner.next());
        libros.add(new Libro(titulo,ISBN,anioPublicacion,autor));
        System.out.println("Libro agregado");

    }
    public void eliminarLibro(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el ISBN del libro:");
        Integer ISBN = Integer.parseInt(scanner.next());
        Libro libro = new Libro();
        libro=buscarLibro(ISBN);
        if(libro.getISBN()!=-1){
            libros.remove(libro);
            System.out.println("Libro eliminado");
        }else{
            System.out.println("El libro ingresado no existe");
        }

    }
    public Libro buscarLibro(Integer ISBN){
        for(Libro libro:libros){
            if(Objects.equals(ISBN, libro.getISBN())){
                return libro;
            }
        }
        return new Libro("Null",-1,0,"Null");
    }
    public  void listarLibrosPorTitulo(){
        Collections.sort(libros, new TituloComparator());
        for (Libro libro:libros){
            System.out.println(libro);
        }
    }
    public void listarLibrosPorAnio(){
        Collections.sort(libros, new AnioComparator());
        for (Libro libro:libros){
            System.out.println(libro);
        }
    }
    public void listarLibrosPorISBN(){
        Collections.sort(libros);
        for (Libro libro:libros){
            System.out.println(libro);
        }
    }

}
