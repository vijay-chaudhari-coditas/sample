package designpatterns.v2.structural.proxy;

public class EmployeeDaoImpl implements EmployeeDao{
    @Override
    public void createEmployee(Employee employee) {
        System.out.println("Employee with name " + employee.getName() + " created");
    }

    @Override
    public Employee getEmployee() {
        System.out.println("Fetching employee");
        return new Employee("Vijay", "1", Role.ADMIN);
    }
}
