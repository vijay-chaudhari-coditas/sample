package designpatterns.v2.structural.proxy;

public class Test {
    public static void main(String[] args) {
        EmployeeDAOProxy employeeDAOProxy = new EmployeeDAOProxy(new EmployeeDaoImpl());
        employeeDAOProxy.createEmployee(new Employee("Vijay", "1", Role.ADMIN));
        employeeDAOProxy.getEmployee();
    }
}
