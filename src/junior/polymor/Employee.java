package junior.polymor;

public class Employee  {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        setName(name);
        setSalary(salary);
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getSalary() {
        return salary;
    }
    public void setSalary(double salary) {
        this.salary = salary;
    }
    public void caculateSalary() {
        System.out.println("基本月薪員工: " + getName() + " 的薪水為: " + getSalary());
    }

}
