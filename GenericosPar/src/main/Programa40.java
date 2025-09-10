package src.main;


import src.genericos.Caixa;
import src.genericos.Par;
import src.genericos.Triplet;
import src.genericos.Util;

import java.util.ArrayList;
import java.util.List;

public class Programa40 {

	public static void main(String[] args) {
//		Par<String,Integer> umPar = new Par<String,Integer>("A", 1);
//		System.out.println(umPar);
//		Par<String,Integer> outroPar = new Par<String,Integer>("B", 1);
//		System.out.println(Util.compare(umPar, outroPar));
//		ArrayList<Par<String,Integer>> lista = new ArrayList<Par<String,Integer>>();
//		lista.add(umPar);
//		lista.add(outroPar);
//		Util.imprime(lista);

//		Triplet<String, Integer, Double> produtoInfo = new Triplet<>("Camisa", 1, 22.30);
//
//		System.out.println(produtoInfo);
//
//		Triplet<Integer, Integer, Integer> numeros = new Triplet<>(10, 20,30);
//
//		System.out.println(numeros.getPrimeiro());

//		String maiorString = Util.maior("Abacate", "Leão");
//		System.out.println(maiorString);
//
//		Integer numeroMaior = Util.maior(10, 3);
//		System.out.println(numeroMaior);
//
//		Double maiorDouble = Util.maior(12.00, 10.00);
//		System.out.println(maiorDouble);


//		Caixa<String> caixa = new Caixa<>();
//		caixa.adicionar("A");
//		String txt = caixa.getConteudo();
//
//		caixa.adicionar(String.valueOf(10));
//
//		Caixa caixaGenerica = new Caixa();
//
//		caixaGenerica.adicionar("Ola");
//		String mensagem = (String) caixaGenerica.getConteudo();
//
//		caixaGenerica.adicionar(10);


		List<Par<String, Integer>> pares = new ArrayList<>();

		pares.add(new Par<>("Chave1", 1));
		pares.add(new Par<>("Chave2", 2));

		Util.imprime(pares);



	}

}
