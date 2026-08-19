import java.util.Locale;
import java.util.Scanner;

public class SistemaBancario {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("\nBEM VINDO AO SISTEMA DO SEU BANCO!");
        System.out.println("PARA ENTRAR EM SUA CONTA VOCÊ PRECISA PREENCHER OS SEGUINTES DADOS: \n");

        Entities banco = new Entities();
        System.out.println("*******************************************");
        System.out.println("Dados iniciais do cliente: \n");

        System.out.print("Nome Completo: ");
        String nome = sc.nextLine();
        System.out.print("Tipo de Conta: ");
        String conta = sc.nextLine();
        System.out.print("Saldo Inicial: ");
        banco.saldo = sc.nextDouble();
        System.out.println("*******************************************\n\n");

        int opcao = 0;

        while (opcao != 4) {

            System.out.println(banco.operacoes());

            System.out.print("\nDigite a opção desejada: ");
            opcao = sc.nextInt();
            System.out.println();

            while (opcao > 4 || opcao < 1) {
                System.out.print("\nDigite uma opção válida: ");
                opcao = sc.nextInt();
            }

            switch (opcao) {
                case 1:
                    System.out.println("Seu saldo atual é de R$" + String.format("%.2f", banco.saldo));
                    break;

                case 2:
                    System.out.print("Qual o valor que será recebido? R$");
                    banco.valorReceber = sc.nextDouble();
                    System.out.println(banco.receberPix());
                    break;

                case 3:
                    if (banco.saldo <= 0){
                        System.out.println("Saldo insuficiente para realizar transferência!");
                    }

                    System.out.print("Qual o valor que será transferido? R$");
                    banco.valorTransferir = sc.nextDouble();

                    while (banco.valorTransferir > banco.saldo){
                        System.out.println("O valor da transferência é maior que o saldo disponível, saldo atual é de R$"+ String.format("%.2f", banco.saldo));
                        System.out.print("Qual valor deseja transferir: R$");
                        banco.valorTransferir = sc.nextDouble();
                    }

                    System.out.println(banco.enviarPix());
                    break;

                case 4:
                    System.out.println("Obrigado por usar nosso sistema, até a próxima!");
                    break;

                default:
                    break;

            }
        }
    }
}