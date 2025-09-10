package src.main;

import java.util.Arrays;
import java.util.Collections;

public class Program1 {

    public static void main(String[] args) {


        int[] numeros = {10, 39, 49, 69, 49, 87, 98};

        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Numeros[" + i + "]= " + numeros[i] + "\n");
        }

        System.out.println("===================================================\n");

        Collections.singletonList(numeros);
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Numero ["+ i +"]= " + numeros[i] + "\n");
        }

    }


}
