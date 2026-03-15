package interfaces;
import classesssss.*;

public  interface EmployeeOperations{

	boolean insertEmployee(Employee e);

	boolean removeEmployee(Employee e);

	Employee searchEmployee(String empId);

	void showAllEmployees();
}

