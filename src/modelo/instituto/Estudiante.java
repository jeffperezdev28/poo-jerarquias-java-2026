/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo.instituto;

/**
 *
 * @author ASUS
 */
public class Estudiante extends Persona {
    private int idEstudiante;
    private String carrera;
    private String nivel;
    private String numeroMatricula;

    public Estudiante() {
    }

    public Estudiante(int idEstudiante, String carrera, String nivel, String numeroMatricula) {
        this.idEstudiante = idEstudiante;
        this.carrera = carrera;
        this.nivel = nivel;
        this.numeroMatricula = numeroMatricula;
    }

    public Estudiante(int idPersona, String nombres, String apellidos, String cedula, String direccion, String telefono, String correoElectronico, String fechaNacimiento, int idEstudiante, String carrera, String nivel, String numeroMatricula) {
        super(idPersona, nombres, apellidos, cedula, direccion, telefono, correoElectronico, fechaNacimiento);
        this.idEstudiante = idEstudiante;
        this.carrera = carrera;
        this.nivel = nivel;
        this.numeroMatricula = numeroMatricula;
    }

    public int getIdEstudiante() { return idEstudiante; }
    public void setIdEstudiante(int idEstudiante) { this.idEstudiante = idEstudiante; }

    public String getCarrera() { return carrera; }
    public void setCarrera(String carrera) { this.carrera = carrera; }

    public String getNivel() { return nivel; }
    public void setNivel(String nivel) { this.nivel = nivel; }

    public String getNumeroMatricula() { return numeroMatricula; }
    public void setNumeroMatricula(String numeroMatricula) { this.numeroMatricula = numeroMatricula; }
    
    
    // ESTRUCTURA DE VALIDAR MATRICULA
    public boolean validarMatricula() {
        if (numeroMatricula == null || numeroMatricula.length() != 11 || getCedula() == null || getCedula().length() != 10) {
            return false;
        }
        String codCarrera = numeroMatricula.substring(0, 4);
        String jornada = numeroMatricula.substring(4, 5);
        String codNivel = numeroMatricula.substring(5, 6);
        String ultimosCedula = numeroMatricula.substring(6, 9);
        String anio = numeroMatricula.substring(9, 11);

        boolean carreraValida = codCarrera.equals(this.carrera) && (codCarrera.equals("TSDS") || codCarrera.equals("TIOT"));
        boolean jornadaValida = jornada.equals("M") || jornada.equals("V") || jornada.equals("N");
        boolean nivelValido = codNivel.equals(this.nivel) && (codNivel.equals("1") || codNivel.equals("2") || codNivel.equals("3") || codNivel.equals("4"));
        boolean cedulaCoincide = ultimosCedula.equals(getCedula().substring(7, 10));
        boolean anioValido = anio.equals("26");

        return carreraValida && jornadaValida && nivelValido && cedulaCoincide && anioValido;
    }
    @Override
    public String toString() {
        return "Estudiante{" + "nombres=" + getNombres() + " " + getApellidos() + ", carrera=" + carrera + ", nivel=" + nivel + ", matricula=" + numeroMatricula + '}';
    }
    
    


}
