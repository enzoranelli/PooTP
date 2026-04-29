package Clases;

public class Libro implements Comparable<Libro>{

    private String titulo;
    private String autor;
    private Integer anioPublicacion;
    private Integer ISBN;

    public Libro(String titulo, Integer ISBN, Integer anioPublicacion, String autor) {
        this.titulo = titulo;
        this.ISBN = ISBN;
        this.anioPublicacion = anioPublicacion;
        this.autor = autor;
    }
    public Libro(){}
    @Override
    public String toString() {
        return "Titulo: "+titulo+" Autor: "+autor+" Año: "+anioPublicacion+" ISBN: "+ISBN;
    }

    @Override
    public int compareTo(Libro o) {
        return Integer.compare(this.ISBN, o.ISBN);
    }

    public Integer getAnioPublicacion() {
        return anioPublicacion;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getISBN() {
        return ISBN;
    }
}
