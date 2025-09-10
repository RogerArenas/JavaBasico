package src.main;

import javax.swing.*;

public class Programa22 {

    public static void main(String[] args) {

        Double value = 0.0;
        String resultado_dado_informado = JOptionPane.showInputDialog("Informe o valor com casa decimal");


        try {
            value = Double.parseDouble(resultado_dado_informado);

            System.out.println("Valor informado: " + value);

        } catch (NumberFormatException e){
            System.out.println("Dado incorreto, por favor digite novamente!!");
            System.out.println(e.getMessage());
            e.printStackTrace();
        }finally {
            System.out.println("Processo encerrado!!!");
        }


    }
}
