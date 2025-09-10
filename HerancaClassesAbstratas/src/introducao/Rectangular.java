package src.introducao;

public class Rectangular extends FiguraBidimensional {

    private Integer largura;
    private Integer altura;

    public Rectangular(Integer x, Integer y, Integer largura, Integer altura) {
        super(x, y);
        this.largura = largura;
        this.altura = altura;

    }

    @Override
    public double area() {
        return largura * altura;
    }

    public Integer getAltura() {
        return altura;
    }

    public Integer getLargura() {
        return largura;
    }
}
