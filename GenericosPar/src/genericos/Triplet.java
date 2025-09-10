package src.genericos;

public class Triplet<T, U, V> {

    private T primeiro;
    private U segundo;
    private V terceiro;

    public Triplet(T primeiro, U segundo, V terceiro){
        this.primeiro = primeiro;
        this.segundo = segundo;
        this.terceiro = terceiro;
    }
    // Getters
    public T getPrimeiro(){
        return primeiro;
    }

    public U getSegundo(){
        return segundo;
    }

    public V getTerceiro() {
        return terceiro;
    }

    @Override
    public String toString() {
        return "Triplet{" +
                "primeiro=" + primeiro +
                ", segundo=" + segundo +
                ", terceiro=" + terceiro +
                '}';
    }
}
