package aula;

public class Quadrado extends FormaBidimensional{

    private double ladoA;
    private double ladoB;

    public Quadrado(String nome, double ladoA, double ladoB) {
        super(nome);
        this.ladoA = ladoA;
        this.ladoB = ladoB;
    }

    @Override
    public double calcularArea() {
        double valorTotal = ladoA * ladoB;
        return valorTotal;
    }

    @Override
    public double calcularPerimetro() {
        double valorTotal = 2 * (ladoA + ladoB);

        return valorTotal;
    }
}
