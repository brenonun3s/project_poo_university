import java.util.Locale;
import java.util.Scanner;
import entidades.Carro;
import entidades.Moto;
import entidades.Veiculo;
import service.GerenciaConcessionaria;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        //DEFININDO A LOCALIDADE PARA EUA PARA USAR O . NO MENU DE FINANCIAMENTO E DESCONTO
        sc.useLocale(Locale.US);

        
        GerenciaConcessionaria gc = new GerenciaConcessionaria();

        int opcao;
        do {
            System.out.println("\n------------------------------SEJA BEM VINDO AO AUTOMANAGER------------------------------");
            System.out.println("(1) - CADASTRAR CARRO");
            System.out.println("(2) - CADASTRAR MOTO");
            System.out.println("(3) - LISTAR VEÍCULOS");
            System.out.println("(4) - CONSULTAR VALOR DE VENDA");
            System.out.println("(5) - SIMULAR FINANCIAMENTO");
            System.out.println("(6) - DELETAR VEÍCULO");
            System.out.println("(0) - ENCERRAR SESSÃO");
            System.out.println("------------------------------------------------------------------------------------------");

            opcao = sc.nextInt();
            sc.nextLine(); 

            switch (opcao) {
                case 1:
                    System.out.println("Digite a marca do carro: ");
                    String marcaC = sc.nextLine();

                    System.out.println("Digite o modelo do carro: ");
                    String modeloC = sc.nextLine();

                    System.out.println("Digite a placa do carro: ");
                    String placaC = sc.nextLine();

                    System.out.println("Digite o ano de fabricação: ");
                    int anoC = sc.nextInt();

                    System.out.println("Digite o preço: ");
                    double precoC = sc.nextDouble();

                    System.out.println("Digite a quantidade de portas: ");
                    int portas = sc.nextInt();

                    System.out.println("Possui ar-condicionado? (true/false): ");
                    boolean ar = sc.nextBoolean();

                    Veiculo carro = new Carro(marcaC, placaC, modeloC, anoC, precoC, portas, ar);
                    gc.adicionarVeiculo(carro);

                    System.out.println("Carro cadastrado com sucesso!");
                    break;

                case 2:
                    System.out.println("Digite a marca da moto: ");
                    String marcaM = sc.nextLine();

                    System.out.println("Digite o modelo da moto: ");
                    String modeloM = sc.nextLine();

                    System.out.println("Digite a placa da moto: ");
                    String placaM = sc.nextLine();

                    System.out.println("Digite o ano de fabricação: ");
                    int anoM = sc.nextInt();

                    System.out.println("Digite o preço: ");
                    double precoM = sc.nextDouble();

                    System.out.println("Digite a cilindrada: ");
                    int cc = sc.nextInt();

                    System.out.println("Possui partida elétrica? (true/false): ");
                    boolean partida = sc.nextBoolean();

                    Veiculo moto = new Moto(marcaM, placaM, modeloM, anoM, precoM, cc, partida);
                    gc.adicionarVeiculo(moto);

                    System.out.println("Moto cadastrada com sucesso!");
                    break;

                case 3:
                    gc.listarVeiculos();
                    break;

                case 4:
                    System.out.println("Digite a placa do veículo: ");
                    String placaV = sc.nextLine();

                    Veiculo vVenda = gc.buscarVeiculo(placaV);
                    if (vVenda != null) {
                        System.out.println("Digite o desconto (ex: 0.10 para 10%): ");
                        double desconto = sc.nextDouble();
                        double valorVenda = vVenda.calcularValorVenda(desconto);
                        System.out.println("Valor de venda com desconto: R$ " + valorVenda);
                    } else {
                        System.out.println("Veículo não encontrado!");
                    }
                    break;

                case 5:
                    System.out.println("Digite a placa do veículo: ");
                    String placaF = sc.nextLine();

                    Veiculo vFin = gc.buscarVeiculo(placaF);
                    if (vFin != null) {
                        System.out.println("Digite a taxa de financiamento (ex: 0.15 para 15%): ");
                        double taxa = sc.nextDouble();
                        double valor = vFin.calcularVendaFinanciamento(taxa);
                        System.out.println("Valor do financiamento: R$ " + valor);
                    } else {
                        System.out.println("Veículo não encontrado!");
                    }
                    break;

                case 6:
                    System.out.println("Digite a placa do veículo a remover: ");
                    String placa = sc.nextLine();

                    boolean removido = gc.removerVeiculo(placa);
                    if (removido) {
                        System.out.println("Veículo removido com sucesso!");
                    } else {
                        System.out.println("Veículo não encontrado!");
                    }
                    break;

                case 0:
                    System.out.println("Sessão encerrada, até a próxima!");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        sc.close();
    }
}
