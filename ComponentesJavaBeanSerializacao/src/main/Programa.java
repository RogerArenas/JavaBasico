//package src.main;
//
//import src.introducao.Pessoa12;
//
//import java.beans.XMLDecoder;
//import java.beans.XMLEncoder;
//import java.io.BufferedInputStream;
//import java.io.BufferedOutputStream;
//import java.io.FileInputStream;
//import java.io.FileOutputStream;
//
//public class Programa {
//
//    public static void main(String[] args) {
//        Pessoa12 p = new Pessoa12();
//        p.setNome("John Doe");
//        p.setIdade(20);
//        XMLEncoder encoder = null;
//        try {
//            encoder = new XMLEncoder(new BufferedOutputStream(new FileOutputStream("pessoa.xml")));
//            encoder.writeObject(p);
//        } catch (Exception e) {
//            System.out.println("Erro ao escrever arquivo");
//        } finally {
//            if (encoder != null) {
//                encoder.close();
//            }
//        }
//        XMLDecoder decoder = null;
//        Pessoa12 outro = null;
//        try {
//            decoder = new XMLDecoder(new BufferedInputStream(new FileInputStream("pessoa.xml")));
//            outro = (Pessoa12) decoder.readObject();
//            System.out.println(outro);
//        } catch (Exception e) {
//            System.out.println("Erro ao ler arquivo");
//        } finally {
//            if (decoder != null) {
//                decoder.close();
//            }
//        }
//    }
//
//}
