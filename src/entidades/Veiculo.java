package entidades;

public abstract class Veiculo {

 private String marca;
 private String placa;
 private String modelo;
 private int anoFabricacao;
 private double preco;
 public int quantidadeRodas;

 public Veiculo() {
  this.marca = "Indefinida";
  this.modelo = "Indefinido";
  this.anoFabricacao = 2000;
  this.preco = 0.0;
  this.quantidadeRodas = 0;
 }

 // CONSTRUTOR SOBRECARREGADO
 public Veiculo(String marca, String placa, String modelo, int anoFabricacao, double preco, int quantidadeRodas) {
  this.marca = marca;
  this.placa = placa;
  this.modelo = modelo;
  this.anoFabricacao = anoFabricacao;
  this.preco = preco;
  this.quantidadeRodas = quantidadeRodas;
 }

 public String getMarca() {
  return marca;
 }

 public void setMarca(String marca) {
  if (marca == null || marca.isBlank()) {
   System.out.println("Marca do Veículo é obrigatório");
   return;
  }
  this.marca = marca;
 }

 public String getPlaca() {
  return placa;
 }

 public void setPlaca(String placa) {
  this.placa = placa;
 }

 public String getModelo() {
  return modelo;
 }

 public void setModelo(String modelo) {
  if (modelo == null || modelo.isBlank()) {
   System.out.println("Modelo do Veículo é obrigatório");
   return;
  }
  this.modelo = modelo;
 }

 public int getAnoFabricacao() {
  return anoFabricacao;
 }

 public void setAnoFabricacao(int anoFabricacao) {
  if (anoFabricacao < 1884) {
   System.out.println("Ano Inválido. Ano de fabricação do veículo mais antigo é de 1884!");
   return;
  }
  this.anoFabricacao = anoFabricacao;
 }

 public double getPreco() {
  return preco;
 }

 public void setPreco(double preco) {
  if (preco <= 0) {
   System.out.println("Preço não pode ser menor ou igual a zero. Digite um valor válido");
   return;
  }
  this.preco = preco;
 }

 public int getQuantidadeRodas() {
  return quantidadeRodas;
 }

 public void setquantidadeRodas(int quantidadeRodas) {
  if (quantidadeRodas <= 0) {
   System.out.println("Quantidade de rodas de um veíulo é obrigatório");
   return;
  }
  this.quantidadeRodas = quantidadeRodas;
 }

 public abstract void exibirInformacoes();

 public abstract double calcularValorVenda(double desconto);

 public abstract double calcularVendaFinanciamento(double taxa);

}
