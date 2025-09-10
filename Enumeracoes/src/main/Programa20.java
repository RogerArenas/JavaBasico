package src.main;


import src.introducao.Cidades;
import src.introducao.Estados;

public class Programa20 {

	public static void main(String[] args) {
//		//Exemplo do enum Naipes
//		for(Naipes n : Naipes.values()) {
//			System.out.println(n);
//		}
//
//		//Exemplo do enum Coin
//		for(Coin c : Coin.values()) {
//			System.out.println(c + " : " + c.value());
//		}

    for(Estados est: Estados.values()){
		System.out.println(est);
	}

	for(Cidades cidades: Cidades.values()){
		System.out.println(cidades + " : " + cidades.valor());
	}






	}

}
