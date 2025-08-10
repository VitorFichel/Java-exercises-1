public class Salary {

    private String name;
    private double GrossSalary;
    private double tax;


    public Salary(String name, double grossSalary, double tax) {
        this.name = name;
        GrossSalary = grossSalary;
        this.tax = tax;
    }

    public String getName() {
        return name;
    }

    public double getGrossSalary() {
        return GrossSalary;
    }

    public double getTax() {
        return tax;
    }

    public double NetSalary() {
        return GrossSalary - tax;
    }

    public void IncreaseSalary(double percentage) {
        GrossSalary *= 1 + (percentage/100);
    }

    public String toString() {
        return ("Employee: " + getName() + ", " + NetSalary());
    }
}
