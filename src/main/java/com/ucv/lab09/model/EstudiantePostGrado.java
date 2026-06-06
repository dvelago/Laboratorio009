package com.ucv.lab09.model;

public class EstudiantePostGrado extends Estudiante {

    private static int contador = 0;
    private String gradoAcademico;

    public EstudiantePostGrado(String apellidos, String nombres, String semestreIngreso,
                               String gradoAcademico) {
        super(null, apellidos, nombres, semestreIngreso);
        contador++;
        setCodigo(generarCodigo());
        this.gradoAcademico = gradoAcademico;
    }

    public String getGradoAcademico() { return gradoAcademico; }
    public void setGradoAcademico(String gradoAcademico) { this.gradoAcademico = gradoAcademico; }
    public static int getContador() { return contador; }

    public String generarCodigo() {
        return String.format("EPOS%04d", contador);
    }

    @Override
    public double pagoParcialPension() {
        if (gradoAcademico.equalsIgnoreCase("Bachiller")) {
            return 400.0;
        } else {
            return 350.0;
        }
    }

    @Override
    public double descuentos() {
        return 0;
    }

    public String mostrarDatosAdicionales() {
        return "\nGrado Académico : " + gradoAcademico;
    }

    @Override
    public String imprimirInformacion() {
        return mostrarInformacion() + mostrarDatosAdicionales() +
                "\nPago Parcial    : S/ " + String.format("%.2f", pagoParcialPension()) +
                "\nDescuentos      : S/ " + String.format("%.2f", descuentos()) +
                "\nPago Final      : S/ " + String.format("%.2f", pagoFinalPension());
    }
}