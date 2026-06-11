package model;

public class Cliente extends Pessoa {
    private int codcli;

    public Cliente(int codcli, String nome) {
        super(nome);
        this.codcli = codcli;
    }

    public int getCodcli() { return codcli; }
    public void setCodcli(int codcli) { this.codcli = codcli; }

    @Override
    public String toString() {
        return "Cliente{codcli=" + codcli + ", nome='" + getNome() + "'}";
    }
}
