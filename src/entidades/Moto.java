package entidades;

public class Moto extends Veiculo {
    private int cilindradas;
    private boolean partidaEletrica;

    public Moto() {
        super();
        this.cilindradas = 0;
        this.partidaEletrica = false;
    }

    public Moto(String marca, String placa, String modelo, int anoFabricacao, double preco, int cilindradas, boolean partidaEletrica) {
        super(marca, placa, modelo, anoFabricacao, preco, 2);
        this.cilindradas = cilindradas;
        this.partidaEletrica = partidaEletrica;
    }

    public int getCilindradas() {
        return cilindradas;
    }

    public void setCilindradas(int cilindradas) {
        this.cilindradas = cilindradas;
    }

    public boolean isPartidaEletrica() {
        return partidaEletrica;
    }

    public void setPartidaEletrica(boolean partidaEletrica) {
        this.partidaEletrica = partidaEletrica;
    }

    @Override
    public void exibirInformacoes() {
        System.out.println("--- Informações da Moto ---");
        System.out.println("Marca: " + getMarca());
        System.out.println("Modelo: " + getModelo());
        System.out.println("Placa: " + getPlaca());
        System.out.println("Ano de Fabricação: " + getAnoFabricacao());
        System.out.println("Preço: R$ " + getPreco());
        System.out.println("Cilindradas: " + cilindradas + "cc");
        System.out.println("Partida Elétrica: " + (partidaEletrica ? "Sim" : "Não"));
        System.out.println("Quantidade de Rodas: " + getQuantidadeRodas());
    }

    // PEGA O VALOR DIGITADO PELO USUÁRIO E CONVERTE PARA PERCENTUAL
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


