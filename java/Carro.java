package model;

public class Carro implements Automovel {
    private String modelo;
    private double peso;

    public Carro(String modelo, double peso) {
        this.modelo = modelo;
        this.peso = peso;
    }

    @Override public String getModelo() { return modelo; }
    @Override public double getPeso() { return peso; }
    @Override public String getTipo() { return "Carro"; }

    public void setModelo(String modelo) { this.modelo = modelo; }
    public void setPeso(double peso) { this.peso = peso; }

    @Override
    public String toString() {
        return "Carro{modelo='" + modelo + "', peso=" + peso + "}";
    }
}
