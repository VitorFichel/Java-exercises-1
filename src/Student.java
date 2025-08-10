public class Student {

    private String nome;
    private double n1;
    private double n2;
    private double n3;

    public Student(String nome, double n1, double n2, double n3) {
        this.nome = nome;
        this.n1 = n1;
        this.n2 = n2;
        this.n3 = n3;
    }

    public String getNome() {
        return nome;
    }

    public double getN1() {
        return n1;
    }

    public double getN2() {
        return n2;
    }

    public double getN3() {
        return n3;
    }

    public String Final() {
        double soma = n1 + n2 + n3;

        if (soma >= 60) {
            return String.format("FINAL GRADE = %.2f\nPASS", soma);
        } else {
            return String.format("FINAL GRADE = %.2f\nFAILED\nMISSING %.2f POINTS", soma, 60.00-soma);
        }

    }

}
