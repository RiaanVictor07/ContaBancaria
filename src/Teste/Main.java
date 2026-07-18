package Teste;

public class Main {
    public static void main(String[] args) {

        System.out.println("=== Teste ContaCorrente ===");
        Conta.ContaCorrente conta2 = new Conta.ContaCorrente(12346, "Aizen", 200, 500);
        conta2.depositar(50);
        conta2.sacar(400); // ultrapassa o saldo normal, testa o cheque especial
        System.out.println("Saldo final ContaCorrente: R$" + String.format("%.2f", conta2.getSaldo()));

        System.out.println("=== Teste ContaPoupanca ===");
        Conta.ContaPoupanca conta3 = new Conta.ContaPoupanca(12345, "Ichigo", 200, 0.01);
        conta3.depositar(100);
        conta3.aplicarRendimento();
        System.out.println("Saldo final ContaPoupanca: R$" + String.format("%.2f", conta3.getSaldo()));

    }
}