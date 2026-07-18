package Conta;

public class ContaCorrente extends ContaBancaria {
    private double limiteChequeEspecial;

    public ContaCorrente(int numeroConta, String titular, double saldo, double limiteChequeEspecial) {
        super(numeroConta, titular, saldo);
        this.limiteChequeEspecial = limiteChequeEspecial;
    }

    @Override
    public void sacar(double valor) {
        double saldoDisponivel = saldo + limiteChequeEspecial;

        if (valor > 0 && valor <= saldoDisponivel) {
            saldo -= valor;

            if (saldo < 0) {
                System.out.println("Saque de R$" + String.format("%.2f", valor) +
                        " realizado utilizando cheque especial. Saldo atual: R$" + String.format("%.2f", saldo));
            } else {
                System.out.println("Saque de R$" + String.format("%.2f", valor) +
                        " realizado com sucesso. Saldo atual: R$" + String.format("%.2f", saldo));
            }
        } else {
            System.out.println("Saldo insuficiente (mesmo com cheque especial) ou valor inválido para saque.");
        }
    }

    public double getLimiteChequeEspecial() {
        return limiteChequeEspecial;
    }

    public void setLimiteChequeEspecial(double limiteChequeEspecial) {
        this.limiteChequeEspecial = limiteChequeEspecial;
    }
}