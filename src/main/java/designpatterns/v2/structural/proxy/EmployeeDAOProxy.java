package designpatterns.v2.structural.proxy;

public class EmployeeDAOProxy implements EmployeeDao {
    private EmployeeDao employeeDAO;

    EmployeeDAOProxy(EmployeeDao employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    @Override
    public void createEmployee(Employee employee) {
        if (employee.getRole() == Role.ADMIN) {
            employeeDAO.createEmployee(employee);
        } else {
            System.out.println("ACCESS DENIED");
        }
    }

    @Override
    public Employee getEmployee() {
        return employeeDAO.getEmployee();
    }
}