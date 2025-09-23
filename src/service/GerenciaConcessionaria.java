package service;

import java.util.ArrayList;

import entidades.Veiculo;

public class GerenciaConcessionaria {
    private ArrayList<Veiculo> veiculos;

    public GerenciaConcessionaria() {
        this.veiculos = new ArrayList<>();
    }

    public void adicionarVeiculo(Veiculo v) {
        veiculos.add(v);
    }

    public boolean removerVeiculo(String placa) {
        return veiculos.removeIf(v -> v.getPlaca().equalsIgnoreCase(placa));
    }

    public Veiculo buscarVeiculo(String placa) {
        for (Veiculo v : veiculos) {
            if (v.getPlaca().equalsIgnoreCase(placa)) {
                return v;
            }
        }
        return null;
    }

    public void listarVeiculos() {
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado!");
        } else {
            for (Veiculo v : veiculos) {
                v.exibirInformacoes();
                System.out.println("----------------------");
            }
        }
    }
}
