package src.main;

import src.geometria.Circulo1;

public class Programa5 {

	public static void main(String[] args) {
		Circulo1 circ1 = new Circulo1();
		Circulo1 circ2 = new Circulo1(1, 2, 4);
		System.out.println("Area = " + circ1.area());
		System.out.println("Area = " + circ2.area());
		System.out.println("Equação= "+ Circulo1.equacaoGeral(2,4,6));
	}

}
