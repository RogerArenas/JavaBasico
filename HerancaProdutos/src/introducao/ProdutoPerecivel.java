package src.introducao;

import java.text.DateFormat;
import java.util.Date;
import java.util.GregorianCalendar;

public class ProdutoPerecivel {
	private Date validade;

	public ProdutoPerecivel(String n, double p, int d, int m, int a) {
		super();
		GregorianCalendar cal = new GregorianCalendar(a, m-1, d); //Subtrair 1 do valor do mês?
		validade = cal.getTime();
	}

	@Override
	public String toString() {
		return super.toString()
				+ "[validade=" + DateFormat.getDateInstance().format(validade) + "]";
	}
}
