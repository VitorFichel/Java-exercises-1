import java.util.Locale;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);  // scanner como static pra usar em outros métodos

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        System.out.print("Digite o numero do problema: ");
        String exe = sc.nextLine();

        switch (exe) {
            case "1":
                RectangleProblem();
                break;
            case "2":
                SalaryProblem();
                break;
            case "3":
                AlunoProblem();
                break;
            default:
                System.out.println("Problema inválido");
                break;
        }
    }

    public static void RectangleProblem() {
        System.out.print("enter the rectangle height and width: ");
        Rectangle rectangle = new Rectangle(sc.nextDouble(), sc.nextDouble());
        System.out.println(rectangle);
    }

    public static void SalaryProblem() {
        System.out.print("enter the name, the gross salary and the tax: ");
        Salary salary = new Salary(sc.nextLine(), sc.nextDouble(), sc.nextDouble());
        System.out.println(salary);
        System.out.println("Which percentege to increase salary?");
        salary.IncreaseSalary(sc.nextDouble());
        System.out.println("Updated data: " +salary);
    }

    public static void AlunoProblem() {
        System.out.print("enter the name and the three grades of the aluno: ");
        Student student = new Student(sc.nextLine(), sc.nextDouble(), sc.nextDouble(), sc.nextDouble());
        System.out.println(student.Final());
    }

}
