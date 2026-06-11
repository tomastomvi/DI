package model;

public class Venda {
    private Cliente cliente;
    private Automovel automovel;
    private int orce;
    private double peso;

    public Venda(Cliente cliente, Automovel automovel, int orce) {
        this.cliente = cliente;
        this.automovel = automovel;
        this.orce = orce;
        this.peso = automovel.getPeso();
    }

    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }

    public Automovel getAutomovel() { return automovel; }
    public void setAutomovel(Automovel automovel) { this.automovel = automovel; }

    public int getOrce() { return orce; }
    public void setOrce(int orce) { this.orce = orce; }

    public double getPeso() { return peso; }

    @Override
    public String toString() {
        return "Venda{cliente=" + cliente.getNome() +
               ", automovel=" + automovel.getModelo() +
               " (" + automovel.getTipo() + ")" +
               ", orce=R$" + orce +
               ", peso=" + peso + "kg}";
    }
}
