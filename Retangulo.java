package aula;

public class Retangulo extends FormaBidimensional{

    private double base;
    private double altura;

    public Retangulo(String nome, double altura, double largura) {
        super(nome);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        double valorTotal = base * altura;

        return valorTotal;
    }

    @Override
    public double calcularPerimetro() {
        double valorTotal = 2 * (base + altura);

        return valorTotal;
    }
}
