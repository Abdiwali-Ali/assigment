package Abstruct_interface;

class PartEmp extends Employee implements Taxable {

    public PartEmp(int id, double salary) {
        super(id, salary);
    }

    @Override
    double calcSalary() {
        return salary;
    }

    @Override
    public double calcTax() {
        return salary * 0.05;
    }
}