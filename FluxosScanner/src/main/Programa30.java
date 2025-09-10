package src.main;

import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

public class Programa30 {

	public static void main(String[] args) throws IOException {
		Scanner s = null;
		try {
			s = new Scanner(new FileReader("C:/Users/rogerio.t.arenas/Desktop/Projetos API em java/JavaBasico/FluxosScanner/entrada.txt"));
			while (s.hasNext()) {
				System.out.println(s);
			}
		} finally {
			if (s != null) {
				s.close();
			}
		}
	}

}
