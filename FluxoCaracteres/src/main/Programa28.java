package src.main;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Programa28 {

	public static void main(String[] args) throws IOException{
		FileReader inputStream = null; //atribui a null a variaveis
        FileWriter outputStream = null; //atribui a null a variaveis
        try {  //Efetua a tentativa para leitura arquivo
            inputStream = new FileReader("entrada.txt");
            outputStream = new FileWriter("saida.txt");
            int c;
            while ((c = inputStream.read()) != -1) {
                outputStream.write(c);
            }
        } finally {
            if (inputStream != null) {
                inputStream.close();
            }
            if (outputStream != null) {
                outputStream.close();
            }
        }
	}

}
