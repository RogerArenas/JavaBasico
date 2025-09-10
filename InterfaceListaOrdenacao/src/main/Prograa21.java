package src.main;

import src.introducao.Pessoa12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class Prograa21 {

	public static void main(String[] args) {
		List<String> lista1 = new ArrayList<String>();
		lista1.add("B");
		lista1.add("C");
		lista1.add("A");
		Collections.sort(lista1);
		System.out.println(lista1);
		
		List<Pessoa12> lista2 = new ArrayList<Pessoa12>();
		lista2.add(new Pessoa12("John Doe", 22));
		lista2.add(new Pessoa12("Mary Doe", 18));
		Collections.sort(lista2);
		System.out.println(lista2);
	}

}
