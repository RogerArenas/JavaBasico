package src.main;

import java.util.ArrayList;
import java.util.Arrays;

public class Programa11 {

    public static void main(String[] args) {
        System.out.println("--------------------------");

        ArrayList<String> palavrinhas = new ArrayList<String>();
        palavrinhas.add("Dadinho");
        palavrinhas.add("Algo");
        palavrinhas.add(1,"Valor");
        for (int i = 0; i < palavrinhas.size(); i++){

            System.out.println(palavrinhas.get(i));
        }
        System.out.println("------------------");
        palavrinhas.remove(0);
        for (int i = 0; i < palavrinhas.size(); i++){
            System.out.println(palavrinhas.get(i));
        }

    }
}
