import Clases.Biblioteca;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Biblioteca biblioteca = new Biblioteca();
        int salir = 0;
        while(salir != 5){
            System.out.println("Ingrese:");
            System.out.println("[1] Ver libros\n[2] Agregar libros");
            salir = Integer.parseInt(scanner.next());
            switch (salir){
                case 1:
                    System.out.println("LIbros");
                    System.out.println(biblioteca.getLibros());
                    break;
                case 2:
                    biblioteca.agregarLibro();
            }
        }


    }
}