package solidprinciples.liskovsubstitution.employee.goosolution;

class EmployeeSalary {
    public static void main(String[] args) {

        Employee emp=new FullTimeEmployeed("garima",90932.23);
        emp.calculateSalary();
        emp=new InternEmployee("abc",0.0);
        emp.calculateSalary();

    }
}

abstract class Employee{
    String name;
    Double salary;
    public Employee(String name,Double salary){
        this.name=name;this.salary=salary;
    }
    abstract double calculateSalary();
}
class FullTimeEmployeed extends Employee{
    public FullTimeEmployeed(String name,Double salary){
        super(name,salary);
    }
    public double calculateSalary(){
        return 3234.3;
    }
}
class InternEmployee extends Employee{
    public InternEmployee(String name,Double salary){
        super(name,salary);
    }
    public double calculateSalary(){
        throw new IllegalArgumentException("no salary for inter");
    }
}