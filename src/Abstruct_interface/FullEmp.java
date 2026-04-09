package Abstruct_interface;
class FullEmp extends Employee implements Taxable, Bonus {

    public FullEmp(int id, double salary) {
        super(id, salary);
    }

    @Override
    double calcSalary() {
        return salary;
    }

    @Override
    public double calcTax() {
        return salary * 0.10;   // ✔ 10%
    }
    @Override
    public double calcBonus() {
        return salary * 0.20;   // ✔ 20%
    }
}
