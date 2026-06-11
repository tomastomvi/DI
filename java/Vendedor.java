package model;

public class Vendedor extends Pessoa {
    private int codvnc;

    public Vendedor(int codvnc, String nome) {
        super(nome);
        this.codvnc = codvnc;
    }

    public int getCodvnc() { return codvnc; }
    public void setCodvnc(int codvnc) { this.codvnc = codvnc; }

    @Override
    public String toString() {
        return "Vendedor{codvnc=" + codvnc + ", nome='" + getNome() + "'}";
    }
}
