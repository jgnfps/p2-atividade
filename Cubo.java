package aula;

public class Cubo extends FormaTridimensional{

    private double lado;

    @Override
    public double calcularArea() {
        double valorTotal = 6 * (lado * lado);
        return valorTotal;
    }

    public Cubo(String nome, double lado) {
        super(nome);
        this.lado = lado;
    }

    @Override
    public double calcularVolume() {
        double valorTotal = lado * lado * lado;

        return valorTotal;
    }
}
