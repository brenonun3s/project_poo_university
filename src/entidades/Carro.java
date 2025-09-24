package entidades;

public class Carro extends Veiculo {
    private int quantidadePortas;
    private boolean arCondicionado;

    public Carro() {
        super();
        this.quantidadePortas = 4;
        this.arCondicionado = false;
    }

    public Carro(String marca, String placa, String modelo, int anoFabricacao, double preco, int quantidadePortas, boolean arCondicionado) {
        super(marca, placa, modelo, anoFabricacao, preco, 4);
        this.quantidadePortas = quantidadePortas;
        this.arCondicionado = arCondicionado;
    }

    public int getQuantidadePortas() {
        return quantidadePortas;
    }

    public void setQuantidadePortas(int quantidadePortas) {
        this.quantidadePortas = quantidadePortas;
    }

    public boolean isArCondicionado() {
        return arCondicionado;
    }

    public void setArCondicionado(boolean arCondicionado) {
        this.arCondicionado = arCondicionado;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("--- Informações do Carro ---");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Placa: " + getPlaca());
        System.out.println("Ano de Fabricação: " + getAnoFabricacao());
        System.out.println("Preço: R$ " + getPreco());
        System.out.println("Quantidade de Portas: " + quantidadePortas);
        System.out.println("Ar Condicionado: " + (arCondicionado ? "Sim" : "Não"));
        System.out.println("Quantidade de Rodas: " + getQuantidadeRodas());
    }

    @Override
    public double calcularValorVenda(double desconto) {
        return getPreco() * (1 - desconto);
    }

    // PEGA O VALOR DIGITADO PELO USUÁRIO E CONVERTE PARA PERCENTUAL
    @Override
    public double calcularVendaFinanciamento(double taxa) {
        return getPreco() * (1 + taxa);
    }
}
