public class Entities {

    public double saldo;
    public double valorTransferir;
    public double valorReceber;

    public String enviarPix(){
        saldo -= valorTransferir;
        return "Transferência enviada, seu saldo atual é de R$" + String.format("%.2f", saldo) + "\n";
    }

    public String receberPix(){
        saldo += valorReceber;
        return "Transferência recebida, seu saldo atual é de R$" + String.format("%.2f", saldo) + "\n";
    }

    public String operacoes(){
        return "\nOPERAÇÕES\n" +
                "1 - Consultar saldo\n" +
                "2 - Receber valor\n" +
                "3 - Transferir valor\n" +
                "4 - Sair";
    }
}
