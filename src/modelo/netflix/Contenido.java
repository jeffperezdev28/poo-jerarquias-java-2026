/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.netflix;

/**
 *
 * @author ASUS
 */
public class Contenido {
    private int idContenido;
    private String titulo;
    private String genero;
    private int anioLanzamiento;
    private String clasificacionEdad; // Ej: "ATP", "+13", "+16", "+18"
    private double calificacionPromedio;

    public Contenido() {
    }

    public Contenido(int idContenido, String titulo, String genero, int anioLanzamiento, String clasificacionEdad, double calificacionPromedio) {
        this.idContenido = idContenido;
        this.titulo = titulo;
        this.genero = genero;
        this.anioLanzamiento = anioLanzamiento;
        this.clasificacionEdad = clasificacionEdad;
        this.calificacionPromedio = calificacionPromedio;
    }

    public int getIdContenido() { return idContenido; }
    public void setIdContenido(int idContenido) { this.idContenido = idContenido; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getAnioLanzamiento() { return anioLanzamiento; }
    public void setAnioLanzamiento(int anioLanzamiento) { this.anioLanzamiento = anioLanzamiento; }

    public String getClasificacionEdad() { return clasificacionEdad; }
    public void setClasificacionEdad(String clasificacionEdad) { this.clasificacionEdad = clasificacionEdad; }

    public double getCalificacionPromedio() { return calificacionPromedio; }
    public void setCalificacionPromedio(double calificacionPromedio) { this.calificacionPromedio = calificacionPromedio; }

    // Método de regla de negocio
    public boolean esAptoParaTodoPublico() {
        return "ATP".equalsIgnoreCase(this.clasificacionEdad);
    }

    @Override
    public String toString() {
        return "Contenido{" + "id=" + idContenido + ", titulo=" + titulo + ", genero=" + genero + ", anio=" + anioLanzamiento + ", clasificacion=" + clasificacionEdad + '}';
    }
}