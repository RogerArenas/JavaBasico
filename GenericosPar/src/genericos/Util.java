package src.genericos;

import java.util.List;

public class Util {
    public static <T, U> boolean compare(Par<T, U> p1, Par<T, U> p2) {
        return p1.getComponente1().equals(p2.getComponente1()) && p1.getComponente2().equals(p2.getComponente2());
    }

    public static <T extends Comparable<T>> int contaMaiorQue(T[] umArray, T elem) {
        int count = 0;
        for (T e : umArray)
            if (e.compareTo(elem) > 0)
                ++count;
        return count;
    }

    public static void imprime(List<Par<String, Integer>> umaListaPar) {
        for (Par elemPar : umaListaPar)
            System.out.print("Componente 1: " + elemPar.getComponente1() + " Componente 2: " + elemPar.getComponente2());

    }


    public static <T extends Comparable<T>> T maior(T a, T b) {
        return a.compareTo(b) > 0 ? a : b;

    }
}
