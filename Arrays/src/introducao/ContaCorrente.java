package src.introducao;

public class ContaCorrente {

    public ContaCorrente(String nome, double saldo, String numConta) {
        this.nome = nome;
        this.saldo = saldo;
        this.numConta = numConta;
    }

    public String extratoConta(String saldo) {

        return ("O saldo da conta é:" + saldo + "reais");
    }


    public void depositar(double valor) {

        if (valor > 0) {
            saldo += valor;
            System.out.println("Deposito de" + valor + "realizado com sucesso!!");
        } else {
            System.out.println("Valor de deposito invalido!!");
        }
    }


    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente ou valor inválido para saque.");
        }
    }

    private String nome;
    private double saldo;
    private String numConta;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNumConta() {
        return numConta;
    }

    public void setNumConta(String numConta) {
        this.numConta = numConta;
    }
}
