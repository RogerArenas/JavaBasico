package src.genericos;

public class Caixa<T> {

    private T conteudo;

    public void adicionar(T conteudo) {
        this.conteudo = conteudo;

    }

    public T getConteudo() {
        return conteudo;
    }


}
