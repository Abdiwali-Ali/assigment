package Abstruct_interface;
abstract class Employee {
    int id;
    double salary;

    public Employee(int id, double salary) {
        this.id = id;
        this.salary = salary;
    }

    abstract double calcSalary();
}
