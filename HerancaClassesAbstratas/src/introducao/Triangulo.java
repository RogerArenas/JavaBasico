package src.introducao;

public class Triangulo extends FiguraBidimensional {

    private int base;
    private int altura;

    public Triangulo(int x, int y, int base, int altura) {
        super(x, y);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return (base * altura) / 2.0;
    }

    public int getBase() {
        return base;
    }

    public int getAltura() {
        return altura;
    }

}
