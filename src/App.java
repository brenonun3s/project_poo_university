import java.util.Scanner;

import entidades.GerenciaConcessionaria;


// COMECEI A CODAR ESSA CLASSE MAS PROVAVELMENTE TERÁ QUE SER AJUSTADO
public class App {
    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        GerenciaConcessionaria gc = new GerenciaConcessionaria();

        System.out
                .println("\n------------------------------SEJA BEM VINDO AO AUTOMANAGER------------------------------");
        System.out.println("\nDIGITE A OPÇÃO QUE DESEJA ACESSAR NO SISTEMA: ");
        System.out.println("(1) - CADASTRAR CARRO");
        System.out.println("(2) - CADASTRAR MOTO");
        System.out.println("(3) - SIMULAR FINANCIAMENTO");
        System.out.println("(4) - CONSULTAR VALOR DE VENDA");
        System.out.println("(5) - ATUALIZAR VEICULO");
        System.out.println("(6) - DELETAR VEICULO");
        System.out.println("(7) - LISTAR VEICULOS DA CONCESSIONÁRIA");
        System.out.println("(0) - ENCERRAR SESSÃO");
        System.out
                .println("------------------------------------------------------------------------------------------");

        int opcao = sc.nextInt();

        switch (opcao) {
            case 1:
          

                break;

            case 2:
                break;

            case 3:

                break;
            case 4:

                break;
            case 5:

                break;
            case 6:

                break;
            case 0:
                System.out.println(
                        "------------------------------SESSÃO ENCERRADA, ATÉ A PRÓXIMA!------------------------------");

                break;
        }
        sc.close();
    }
}
