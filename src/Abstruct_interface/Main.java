package Abstruct_interface;
public class Main {
    public static void main(String[] args) {

        // Full-time employee
        FullEmp emp1 = new FullEmp(1, 1000);

        System.out.println("FullTime Employee:");
        System.out.println("Salary: " + emp1.calcSalary());
        System.out.println("Tax: " + emp1.calcTax());
        System.out.println("Bonus: " + emp1.calcBonus());

        System.out.println("---------------------");

        // Part-time employee
        PartEmp emp2 = new PartEmp(2, 500);

        System.out.println("PartTime Employee:");
        System.out.println("Salary: " + emp2.calcSalary());
        System.out.println("Tax: " + emp2.calcTax());
    }
}