import model.*;
import service.SistemaVendaCarros;

public class Main {
    public static void main(String[] args) {

        SistemaVendaCarros sistema = new SistemaVendaCarros();

        // --- Manter Cliente ---
        sistema.adicionarCliente(new Cliente(1, "Ana Lima"));
        sistema.adicionarCliente(new Cliente(2, "Carlos Souza"));
        sistema.listarClientes();

        System.out.println();

        // --- Manter Produto ---
        sistema.adicionarAutomovel(new Carro("Civic 2024", 1350.0));
        sistema.adicionarAutomovel(new Carro("Onix 2023", 1180.0));
        sistema.adicionarAutomovel(new Caminhao("Scania R450", 8500.0, 25000.0));
        sistema.listarAutomoveis();

        System.out.println();

        // --- Realizar Venda ---
        sistema.realizarVenda(1, "Civic 2024", 130000);
        sistema.realizarVenda(2, "Scania R450", 450000);

        System.out.println();

        sistema.listarVendas();
    }
}
