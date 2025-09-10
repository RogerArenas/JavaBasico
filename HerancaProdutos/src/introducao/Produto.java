package src.introducao;

public class Produto implements Comparable<Produto>{
	private String nome;
	private double preco;

	public Produto(String nome, double preco) {
		super();
		this.nome = nome;
		this.preco = preco;
	}

	public String getNome() {
		return nome;
	}

	public double getPreco() {
		return preco;
	}

	public void setPreco(double preco) {
		this.preco = preco;
	}

	@Override
	public String toString() {
		return super.toString()
		         + "[nome=" + nome + ","
		         + "preco=" + preco + "]";
	}


	@Override
	public int compareTo(Produto s) {
		if (this.preco < s.preco) {
			return -1;
		} else if (this.preco > s.preco) {
			return 1;
		} else {
			return 0;
		}
	}
}
