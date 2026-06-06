package com.ucv.lab09.model;

public class EstudiantePreGrado extends Estudiante {

    private static int contador = 0;
    private String categoria;
    private double promedioPonderado;
    private String colegioProcedencia;

    public EstudiantePreGrado(String apellidos, String nombres, String semestreIngreso,
                              String categoria, double promedioPonderado, String colegioProcedencia) {
        super(null, apellidos, nombres, semestreIngreso);
        contador++;
        setCodigo(generarCodigo());
        this.categoria = categoria;
        this.promedioPonderado = promedioPonderado;
        this.colegioProcedencia = colegioProcedencia;
    }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }
    public double getPromedioPonderado() { return promedioPonderado; }
    public void setPromedioPonderado(double promedioPonderado) { this.promedioPonderado = promedioPonderado; }
    public String getColegioProcedencia() { return colegioProcedencia; }
    public void setColegioProcedencia(String colegioProcedencia) { this.colegioProcedencia = colegioProcedencia; }
    public static int getContador() { return contador; }

    public String generarCodigo() {
        return String.format("EPRE%04d", contador);
    }

    @Override
    public double pagoParcialPension() {
        if (categoria.equalsIgnoreCase("A")) {
            return colegioProcedencia.equalsIgnoreCase("Estatal") ? 320.0 : 450.0;
        } else {
            return colegioProcedencia.equalsIgnoreCase("Estatal") ? 300.0 : 420.0;
        }
    }

    @Override
    public double descuentos() {
        if (promedioPonderado > 13) {
            return pagoParcialPension() * DESCUENTO_PROMEDIO;
        } else {
            return 0;
        }
    }

    public String mostrarDatosAdicionales() {
        return "\nCategoría       : " + categoria +
                "\nPromedio        : " + String.format("%.2f", promedioPonderado) +
                "\nColegio         : " + colegioProcedencia;
    }

    @Override
    public String imprimirInformacion() {
        return mostrarInformacion() + mostrarDatosAdicionales() +
                "\nPago Parcial    : S/ " + String.format("%.2f", pagoParcialPension()) +
                "\nDescuentos (8%) : S/ " + String.format("%.2f", descuentos()) +
                "\nPago Final      : S/ " + String.format("%.2f", pagoFinalPension());
    }
}