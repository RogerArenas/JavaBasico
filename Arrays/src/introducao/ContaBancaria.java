package src.introducao;

public class ContaBancaria {
    private String titular;
    private double saldo;
    private int numeroConta;

    // Construtor
    public ContaBancaria(String titular, int numeroConta) {
        this.titular = titular;
        this.numeroConta = numeroConta;
        this.saldo = 0.0; // Saldo inicial é zero
    }

    // Método para depositar dinheiro
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
            System.out.println("Depósito de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("Valor inválido para depósito.");
        }
    }

    // Método para sacar dinheiro
    public void sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            System.out.println("Saque de R$" + valor + " realizado com sucesso!");
        } else {
            System.out.println("Saldo insuficiente ou valor inválido para saque.");
        }
    }

    // Método para exibir o saldo atual
    public void exibirSaldo() {
        System.out.println("Saldo atual da conta (" + numeroConta + "): R$" + saldo);
    }

    // Método para obter o titular da conta
    public String getTitular() {
        return titular;
    }

    // Método para obter o saldo da conta
    public double getSaldo() {
        return saldo;
    }

    // Método para obter o número da conta
    public int getNumeroConta() {
        return numeroConta;
    }

    public static void main(String[] args) {
        // Criando uma conta bancária
        ContaBancaria conta = new ContaBancaria("João", 12345);

        // Testando os métodos
        conta.depositar(500);
        conta.sacar(200);
        conta.exibirSaldo(); // Deve mostrar 300
    }
}
