package model;

public class Caminhao implements Automovel {
    private String modelo;
    private double peso;
    private double cargaMaxima;

    public Caminhao(String modelo, double peso, double cargaMaxima) {
        this.modelo = modelo;
        this.peso = peso;
        this.cargaMaxima = cargaMaxima;
    }

    @Override public String getModelo() { return modelo; }
    @Override public double getPeso() { return peso; }
    @Override public String getTipo() { return "Caminhao"; }

    public double getCargaMaxima() { return cargaMaxima; }
    public void setCargaMaxima(double cargaMaxima) { this.cargaMaxima = cargaMaxima; }
    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setPeso(double peso) { this.peso = peso; }

    @Override
    public String toString() {
        return "Caminhao{modelo='" + modelo + "', peso=" + peso + ", cargaMaxima=" + cargaMaxima + "}";
    }
}
