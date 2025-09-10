package src.main;


import src.introducao.Produto;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Programa55 {

	public static void main(String[] args) {

		List<Produto> listaProdutos = new ArrayList<Produto>();

		listaProdutos.add(new Produto("Alicate", 1.0));
		listaProdutos.add(new Produto("Pomada", 1.0));
		listaProdutos.add(new Produto("CortadorDeUnha", 1.0));

		Collections.sort(listaProdutos);
		System.out.println(listaProdutos)
		;
		for (Produto e : listaProdutos){
			System.out.println("Nome" + e.getNome() + "Idade" + e.getPreco());
		}





	}

}
