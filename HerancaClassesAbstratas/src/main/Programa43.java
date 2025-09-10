package src.main;


import src.introducao.Circulo;
import src.introducao.FiguraBidimensional;
import src.introducao.Rectangular;
import src.introducao.Triangulo;

public class Programa43 {

	public static void main(String[] args) {
		FiguraBidimensional[] figuras = new FiguraBidimensional[3];

		figuras[0] = new Circulo(1,2,3);
		figuras[1] = new Triangulo(5,6,7,8);
		figuras[2] = new Rectangular(1,2,3,4);

		for(FiguraBidimensional bidimensional: figuras){
			System.out.println("Area da figura: " + bidimensional.area());
				if(bidimensional instanceof Circulo){
					Circulo circulo = (Circulo) bidimensional;
					System.out.println("Raio do circulo: " + circulo.getRaio());
				} else if (bidimensional instanceof Rectangular) {
					Rectangular rectangular = (Rectangular) bidimensional;
					System.out.println("Altura do retangulo: " + rectangular.getAltura());
					System.out.println("Largura do retangulo: " + rectangular.getLargura());

				} else if (bidimensional instanceof Triangulo) {
					Triangulo triangulo = (Triangulo) bidimensional;
					System.out.println("Base do triangulo: " + triangulo.getBase());
					System.out.println("Altura do triangulo: " + triangulo.getAltura());

				}

		}
	}

}
