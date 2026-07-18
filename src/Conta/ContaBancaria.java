package Conta;

public class ContaBancaria {
   protected int numeroConta;
   protected String titular;
   protected double saldo;

    public ContaBancaria(int numeroConta, String titular, double saldo) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.saldo = saldo;
    }

    public void depositar(double valor){
       if (valor >= 0) {
           saldo += valor;
           System.out.println("Depósito de R$" + valor + " realizado com sucesso. Saldo atual: R$" + saldo);
       }else {
              System.out.println("Valor inválido para depósito.");
       }
   }
  public void sacar(double valor){
if(valor <= saldo && valor > 0){
    saldo -= valor;
    System.out.println("Saque de R$" + valor + " realizado com sucesso. Saldo atual: R$" + saldo);
}else{
    System.out.println("Saldo insuficiente ou valor inválido para saque.");
}
   }

    public int getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(int numeroConta) {
        this.numeroConta = numeroConta;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
}
