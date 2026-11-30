/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.netflix;

/**
 *
 * @author ASUS
 */
public class Serie extends Contenido {
    private int numeroTemporadas;
    private int episodiosPorTemporada;
    private int duracionPromedioEpisodio;

    public Serie() {
    }

    public Serie(int numeroTemporadas, int episodiosPorTemporada, int duracionPromedioEpisodio) {
        this.numeroTemporadas = numeroTemporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
        this.duracionPromedioEpisodio = duracionPromedioEpisodio;
    }

    public Serie(int idContenido, String titulo, String genero, int anioLanzamiento, String clasificacionEdad, double calificacionPromedio, int numeroTemporadas, int episodiosPorTemporada, int duracionPromedioEpisodio) {
        super(idContenido, titulo, genero, anioLanzamiento, clasificacionEdad, calificacionPromedio);
        this.numeroTemporadas = numeroTemporadas;
        this.episodiosPorTemporada = episodiosPorTemporada;
        this.duracionPromedioEpisodio = duracionPromedioEpisodio;
    }

    public int getNumeroTemporadas() { return numeroTemporadas; }
    public void setNumeroTemporadas(int numeroTemporadas) { this.numeroTemporadas = numeroTemporadas; }

    public int getEpisodiosPorTemporada() { return episodiosPorTemporada; }
    public void setEpisodiosPorTemporada(int episodiosPorTemporada) { this.episodiosPorTemporada = episodiosPorTemporada; }

    public int getDuracionPromedioEpisodio() { return duracionPromedioEpisodio; }
    public void setDuracionPromedioEpisodio(int duracionPromedioEpisodio) { this.duracionPromedioEpisodio = duracionPromedioEpisodio; }

    // Método de lógica de negocio
    public int calcularTiempoTotalMaraton() {
        return numeroTemporadas * episodiosPorTemporada * duracionPromedioEpisodio;
    }

    @Override
    public String toString() {
        return "Serie{" + "titulo=" + getTitulo() + ", temporadas=" + numeroTemporadas + ", tiempoTotalMaraton=" + calcularTiempoTotalMaraton() + " min}";
    }
}