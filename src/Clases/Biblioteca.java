package Clases;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Scanner;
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
    public Libro buscarLibro(Integer ISBN){
        for(Libro libro:libros){
            if(Objects.equals(ISBN, libro.getISBN())){
                return libro;
            }
        }
        return new Libro("Null",-1,0,"Null");
    }
}
