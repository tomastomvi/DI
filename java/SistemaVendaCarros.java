package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaVendaCarros {

    private List<Cliente> clientes = new ArrayList<>();
    private List<Automovel> automoveis = new ArrayList<>();
    private List<Venda> vendas = new ArrayList<>();

    // --- Manter Cliente ---

    public void adicionarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("Cliente cadastrado: " + cliente);
    }

    public void removerCliente(int codcli) {
        clientes.removeIf(c -> c.getCodcli() == codcli);
        System.out.println("Cliente " + codcli + " removido.");
    }

    public Cliente buscarCliente(int codcli) {
        return clientes.stream()
                .filter(c -> c.getCodcli() == codcli)
                .findFirst().orElse(null);
    }

    public void listarClientes() {
        System.out.println("=== Clientes ===");
        clientes.forEach(System.out::println);
    }

    // --- Manter Produto (Automovel) ---

    public void adicionarAutomovel(Automovel automovel) {
        automoveis.add(automovel);
        System.out.println("Automóvel cadastrado: " + automovel);
    }

    public void removerAutomovel(String modelo) {
        automoveis.removeIf(a -> a.getModelo().equalsIgnoreCase(modelo));
        System.out.println("Automóvel '" + modelo + "' removido.");
    }

    public void listarAutomoveis() {
        System.out.println("=== Automóveis ===");
        automoveis.forEach(System.out::println);
    }

    // --- Realizar Venda ---

    public Venda realizarVenda(int codcli, String modeloAutomovel, int orce) {
        Cliente cliente = buscarCliente(codcli);
        if (cliente == null) {
            System.out.println("Erro: cliente não encontrado.");
            return null;
        }

        Automovel automovel = automoveis.stream()
                .filter(a -> a.getModelo().equalsIgnoreCase(modeloAutomovel))
                .findFirst().orElse(null);

        if (automovel == null) {
            System.out.println("Erro: automóvel não encontrado.");
            return null;
        }

        Venda venda = new Venda(cliente, automovel, orce);
        vendas.add(venda);
        System.out.println("Venda realizada: " + venda);
        return venda;
    }

    public void listarVendas() {
        System.out.println("=== Vendas ===");
        vendas.forEach(System.out::println);
    }
}
