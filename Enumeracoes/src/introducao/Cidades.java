package src.introducao;

public enum Cidades {

    SANTO_ANDRE(1), MAUA(2), SãoMateus(3);

    private final int valor;

    Cidades(int valor) {
        this.valor = valor;

    }

    public int valor() {
        return valor;
    }
}
