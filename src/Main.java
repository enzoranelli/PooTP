import Clases.Biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int salir = 0;
        while(salir != 6){
            System.out.println("Ingrese:");
            System.out.println("[1]Agregar libros\n[2] Ver libros ordenados por ISBN\n[3]Listar libros por titulo\n" +
                    "[4]Listar libros por año\n[5]Eliminar libro por ISBN\n[6]Salir");
            salir = Integer.parseInt(scanner.next());
            switch (salir){
                case 1:
                    biblioteca.agregarLibro();
                    break;
                case 2:
                    System.out.println("Libros ordenados por ISBN:");
                    biblioteca.listarLibrosPorISBN();
                    break;
                case 3:
                    System.out.println("Libros ordenados por titulo:");
                   biblioteca.listarLibrosPorTitulo();
                    break;
                case 4:
                    System.out.println("Libros ordenados por año:");
                    biblioteca.listarLibrosPorAnio();
                    break;
                case 5:
                    biblioteca.eliminarLibro();
                    break;
                case 6:
                    System.out.println("Programa de Biblioteca finalizado");
                default:
                    System.out.println("Opcion no valida");
            }
        }


    }
}