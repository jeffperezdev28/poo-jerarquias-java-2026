/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.netflix;

/**
 *
 * @author ASUS
 */
public class Pelicula extends Contenido {
    private int duracionMinutos;
    private String director;

    public Pelicula() {
    }

    public Pelicula(int duracionMinutos, String director) {
        this.duracionMinutos = duracionMinutos;
        this.director = director;
    }

    public Pelicula(int idContenido, String titulo, String genero, int anioLanzamiento, String clasificacionEdad, double calificacionPromedio, int duracionMinutos, String director) {
        super(idContenido, titulo, genero, anioLanzamiento, clasificacionEdad, calificacionPromedio);
        this.duracionMinutos = duracionMinutos;
        this.director = director;
    }

    public int getDuracionMinutos() { return duracionMinutos; }
    public void setDuracionMinutos(int duracionMinutos) { this.duracionMinutos = duracionMinutos; }

    public String getDirector() { return director; }
    public void setDirector(String director) { this.director = director; }

    // Método de lógica de negocio
    public double calcularDuracionHoras() {
        return Math.round((duracionMinutos / 60.0) * 100.0) / 100.0;
    }

    @Override
    public String toString() {
        return "Pelicula{" + "titulo=" + getTitulo() + ", director=" + director + ", duracion=" + duracionMinutos + " min (" + calcularDuracionHoras() + " h)}";
    }
}