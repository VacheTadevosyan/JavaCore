package homeworks.employee2;

import homeworks.employee2.exception.CompanyNotFoundException;
import homeworks.employee2.exception.DuplicateEmployeeException;
import homeworks.employee2.exception.EmployeeAlreadyFiredException;
import homeworks.employee2.exception.EmployeeNotFoundException;
import homeworks.employee2.exception.InvalidSalaryException;

import java.util.Arrays;
import java.util.Scanner;

public class EmployeeDemo {
    private static Scanner scanner = new Scanner(System.in);
    private static EmployeeStorage employeeStorage = new EmployeeStorage();
    private static CompanyStorage companyStorage = new CompanyStorage();

    private static final String EXIT = "0";
    private static final String ADD_EMPLOYEE = "1";
    private static final String PRINT_ALL_EMPLOYEES = "2";
    private static final String SEARCH_EMPLOYEE_BY_ID = "3";
    private static final String SEARCH_EMPLOYEE_BY_COMPANY_NAME = "4";
    private static final String ADD_COMPANY = "5";
    private static final String PRINT_ALL_COMPANIES = "6";
    private static final String SEARCH_COMPANY_BY_ID = "7";
    private static final String SEARCH_EMPLOYEE_BY_COMPANY_ID = "8";
    private static final String CHANGE_EMPLOYEE_COMPANY = "9";
    private static final String PRINT_EMPLOYEE_COMPANY = "10";
    private static final String CHANGE_EMPLOYEE_STATUS = "11";
    private static final String SEARCH_EMPLOYEES_BY_STATUS = "12";
    private static final String SEARCH_EMPLOYEES_BY_DEPARTMENT = "13";
    private static final String CHANGE_EMPLOYEE_SALARY = "14";
    private static final String PRINT_AVAILABLE_STATUSES = "15";
    private static final String PRINT_AVAILABLE_DEPARTMENTS = "16";
    private static final String COUNT_EMPLOYEES_BY_COMPANY = "17";
    private static final String TOTAL_SALARY_BY_COMPANY = "18";
    private static final String HIGHEST_SALARY_EMPLOYEE = "19";
    private static final String DELETE_EMPLOYEE = "20";
    private static final String DELETE_COMPANY = "21";

    private static void printCommands() {
        System.out.println("========== EMPLOYEE MANAGEMENT ==========");
        System.out.println();
        System.out.println(EXIT + "  - EXIT");
        System.out.println();
        System.out.println(ADD_EMPLOYEE + "  - ADD EMPLOYEE");
        System.out.println(PRINT_ALL_EMPLOYEES + "  - PRINT ALL EMPLOYEES");
        System.out.println(SEARCH_EMPLOYEE_BY_ID + "  - SEARCH EMPLOYEE BY ID");
        System.out.println(SEARCH_EMPLOYEE_BY_COMPANY_NAME + "  - SEARCH EMPLOYEES BY COMPANY NAME");
        System.out.println();
        System.out.println(ADD_COMPANY + "  - ADD COMPANY");
        System.out.println(PRINT_ALL_COMPANIES + "  - PRINT ALL COMPANIES");
        System.out.println(SEARCH_COMPANY_BY_ID + "  - SEARCH COMPANY BY ID");
        System.out.println(SEARCH_EMPLOYEE_BY_COMPANY_ID + "  - PRINT EMPLOYEES BY COMPANY ID");
        System.out.println(CHANGE_EMPLOYEE_COMPANY + "  - CHANGE EMPLOYEE COMPANY");
        System.out.println(PRINT_EMPLOYEE_COMPANY + " - PRINT EMPLOYEE COMPANY");
        System.out.println();
        System.out.println(CHANGE_EMPLOYEE_STATUS + " - CHANGE EMPLOYEE STATUS");
        System.out.println(SEARCH_EMPLOYEES_BY_STATUS + " - SEARCH EMPLOYEES BY STATUS");
        System.out.println(SEARCH_EMPLOYEES_BY_DEPARTMENT + " - SEARCH EMPLOYEES BY DEPARTMENT");
        System.out.println(CHANGE_EMPLOYEE_SALARY + " - CHANGE EMPLOYEE SALARY");
        System.out.println(PRINT_AVAILABLE_STATUSES + " - PRINT AVAILABLE STATUSES");
        System.out.println(PRINT_AVAILABLE_DEPARTMENTS + " - PRINT AVAILABLE DEPARTMENTS");
        System.out.println();
        System.out.println(COUNT_EMPLOYEES_BY_COMPANY + " - COUNT EMPLOYEES BY COMPANY");
        System.out.println(TOTAL_SALARY_BY_COMPANY + " - CALCULATE TOTAL SALARY BY COMPANY");
        System.out.println(HIGHEST_SALARY_EMPLOYEE + " - FIND EMPLOYEE WITH HIGHEST SALARY");
        System.out.println(DELETE_EMPLOYEE + " - DELETE EMPLOYEE");
        System.out.println(DELETE_COMPANY + " - DELETE COMPANY");
        System.out.println();
        System.out.println("=========================================");
    }

    private static void searchEmployeeByCompanyName() {
        System.out.println("Enter company name:");
        String name = scanner.nextLine();
        employeeStorage.printByCompanyName(name);
    }

    private static void countEmployeeByCompany() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();

        Company company;
        try {
            company = companyStorage.getById(id);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        int count = employeeStorage.countByCompanyId(id);
        if (count == 0) {
            System.out.println("No employees found.\n");
            return;
        }

        System.out.println("Company: " + company.getName());
        System.out.println("Employees count: " + count + "\n");
    }

    private static void calculateTotalSalaryByCompany() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();

        Company company;
        try {
            company = companyStorage.getById(id);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        System.out.println("Company: " + company.getName());
        System.out.println("Total salary: " + employeeStorage.getTotalSalaryByCompanyId(id) + "\n");
    }

    private static void findHighestSalaryEmployee() {
        Employee employee = employeeStorage.getHighestSalaryEmployee();
        if (employee == null) {
            System.out.println("Employee list is empty!\n");
            return;
        }

        System.out.println("Employee with highest salary:");
        System.out.println(employee);
    }

    private static void deleteEmployee() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine();

        if (employeeStorage.deleteById(id)) {
            System.out.println("Employee successfully deleted!\n");
        } else {
            System.out.println("Employee not found!\n");
        }
    }

    private static void deleteCompany() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();

        try {
            companyStorage.getById(id);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        int count = employeeStorage.countByCompanyId(id);
        if (count > 0) {
            System.out.println("Cannot delete company.");
            System.out.println("Company has " + count + " employees.\n");
            return;
        }

        companyStorage.deleteById(id);
        System.out.println("Company successfully deleted!\n");
    }

    private static void searchEmployeeByCompanyId() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();

        Company company;
        try {
            company = companyStorage.getById(id);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        System.out.println("Company: " + company.getName() + "\n");
        employeeStorage.printByCompanyId(id);
    }

    private static void searchCompanyById() {
        System.out.println("Enter company ID:");
        String id = scanner.nextLine();

        Company company;
        try {
            company = companyStorage.getById(id);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        System.out.println("Company found:\n");
        System.out.println(company);
    }

    private static void searchEmployeeByID() {
        System.out.println("Enter employee ID:");
        String id = scanner.nextLine();

        Employee employee;
        try {
            employee = employeeStorage.getById(id);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        System.out.println("Employee found:");
        System.out.println(employee.getName() + " " + employee.getSurname());
        System.out.println("Position: " + employee.getPosition());
        System.out.println("Company: " + employee.getCompany().getName() + "\n");
    }

    private static void changeEmployeeCompany() {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine();

        Employee employee;
        try {
            employee = employeeStorage.getById(employeeId);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        System.out.println("Current company: " + employee.getCompany().getName());

        System.out.println("Enter new company ID:");
        String companyId = scanner.nextLine();

        Company company;
        try {
            company = companyStorage.getById(companyId);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        employee.setCompany(company);

        System.out.println("Employee company successfully changed!");
        System.out.println("New company: " + employee.getCompany().getName() + "\n");
    }

    private static void printEmployeeCompany() {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine();

        Employee employee;
        try {
            employee = employeeStorage.getById(employeeId);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        System.out.println("Employee: " + employee.getName() + " " + employee.getSurname() + "\n");
        System.out.println("Company information:");
        System.out.println(employee.getCompany());
    }

    private static void addCompany() {
        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        System.out.println("Enter company name:");
        String name = scanner.nextLine();

        System.out.println("Enter industry:");
        String industry = scanner.nextLine();

        System.out.println("Enter country:");
        String country = scanner.nextLine();

        Company company = new Company(companyId, name, industry, country);

        companyStorage.add(company);
    }

    private static void addEmployee() {
        System.out.println("Enter employee name:");
        String name = scanner.nextLine();

        System.out.println("Enter employee surname:");
        String surname = scanner.nextLine();

        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine();

        System.out.println("Enter employee salary:");
        double salary;
        try {
            salary = Double.parseDouble(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid salary! Salary must be a number.\n");
            return;
        }

        System.out.println("Enter employee position:");
        String position = scanner.nextLine();

        Department department = readDepartment();
        if (department == null) {
            return;
        }

        System.out.println("Enter company ID:");
        String companyId = scanner.nextLine();

        Company company;
        try {
            company = companyStorage.getById(companyId);
        } catch (CompanyNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("Please add the company first.\n");
            return;
        }

        try {
            Employee employee = new Employee(
                    name,
                    surname,
                    employeeId,
                    salary,
                    company,
                    position,
                    department
            );
            employeeStorage.add(employee);
            System.out.println("Employee successfully added!\n");
        } catch (InvalidSalaryException | DuplicateEmployeeException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static Department readDepartment() {
        System.out.println("Enter department:");
        String input = scanner.nextLine().trim().toUpperCase();
        try {
            return Department.valueOf(input);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Department " + input + " does not exist.");
            System.out.println("Available departments: " + Arrays.toString(Department.values()) + "\n");
            return null;
        }
    }

    private static EmployeeStatus readStatus(String prompt) {
        System.out.println(prompt);
        String input = scanner.nextLine().trim().toUpperCase();
        try {
            return EmployeeStatus.valueOf(input);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: Status " + input + " does not exist.");
            System.out.println("Available statuses: " + Arrays.toString(EmployeeStatus.values()) + "\n");
            return null;
        }
    }

    private static void changeEmployeeStatus() {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine();

        Employee employee;
        try {
            employee = employeeStorage.getById(employeeId);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        System.out.println("Current status: " + employee.getStatus() + "\n");

        EmployeeStatus status = readStatus("Enter new status:");
        if (status == null) {
            return;
        }

        try {
            employee.setStatus(status);
            System.out.println("Employee status successfully updated.\n");
        } catch (EmployeeAlreadyFiredException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        }
    }

    private static void searchEmployeesByStatus() {
        EmployeeStatus status = readStatus("Enter status:");
        if (status == null) {
            return;
        }
        employeeStorage.printByStatus(status);
    }

    private static void searchEmployeesByDepartment() {
        Department department = readDepartment();
        if (department == null) {
            return;
        }
        employeeStorage.printByDepartment(department);
    }

    private static void changeEmployeeSalary() {
        System.out.println("Enter employee ID:");
        String employeeId = scanner.nextLine();

        Employee employee;
        try {
            employee = employeeStorage.getById(employeeId);
        } catch (EmployeeNotFoundException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
            return;
        }

        System.out.println("Current salary: " + employee.getSalary() + "\n");

        System.out.println("Enter new salary:");
        try {
            double newSalary = Double.parseDouble(scanner.nextLine().trim());
            employee.setSalary(newSalary);
            System.out.println("Salary successfully updated.\n");
        } catch (NumberFormatException e) {
            System.out.println("Error: Salary must be a number.\n");
        } catch (InvalidSalaryException e) {
            System.out.println("Error: " + e.getMessage() + "\n");
        } finally {
            System.out.println("Operation finished.\n");
        }
    }

    private static void printAvailableStatuses() {
        System.out.println("Available statuses:\n");
        for (EmployeeStatus status : EmployeeStatus.values()) {
            System.out.println(status);
        }
        System.out.println();
    }

    private static void printAvailableDepartments() {
        System.out.println("Available departments:\n");
        for (Department department : Department.values()) {
            System.out.println(department + " - " + department.getDescription());
        }
        System.out.println();
    }

    public static void main(String[] args) {
        initData();
        boolean isRun = true;

        while (isRun) {
            printCommands();

            String command = scanner.nextLine();
            switch (command) {
                case EXIT:
                    System.out.println("Program finished.");
                    isRun = false;
                    break;
                case ADD_EMPLOYEE:
                    addEmployee();
                    break;
                case PRINT_ALL_EMPLOYEES:
                    employeeStorage.printAll();
                    break;
                case SEARCH_EMPLOYEE_BY_ID:
                    searchEmployeeByID();
                    break;
                case SEARCH_EMPLOYEE_BY_COMPANY_NAME:
                    searchEmployeeByCompanyName();
                    break;
                case ADD_COMPANY:
                    addCompany();
                    break;
                case PRINT_ALL_COMPANIES:
                    companyStorage.printAll();
                    break;
                case SEARCH_COMPANY_BY_ID:
                    searchCompanyById();
                    break;
                case SEARCH_EMPLOYEE_BY_COMPANY_ID:
                    searchEmployeeByCompanyId();
                    break;
                case CHANGE_EMPLOYEE_COMPANY:
                    changeEmployeeCompany();
                    break;
                case PRINT_EMPLOYEE_COMPANY:
                    printEmployeeCompany();
                    break;
                case COUNT_EMPLOYEES_BY_COMPANY:
                    countEmployeeByCompany();
                    break;
                case TOTAL_SALARY_BY_COMPANY:
                    calculateTotalSalaryByCompany();
                    break;
                case HIGHEST_SALARY_EMPLOYEE:
                    findHighestSalaryEmployee();
                    break;
                case DELETE_EMPLOYEE:
                    deleteEmployee();
                    break;
                case DELETE_COMPANY:
                    deleteCompany();
                    break;
                case CHANGE_EMPLOYEE_STATUS:
                    changeEmployeeStatus();
                    break;
                case SEARCH_EMPLOYEES_BY_STATUS:
                    searchEmployeesByStatus();
                    break;
                case SEARCH_EMPLOYEES_BY_DEPARTMENT:
                    searchEmployeesByDepartment();
                    break;
                case CHANGE_EMPLOYEE_SALARY:
                    changeEmployeeSalary();
                    break;
                case PRINT_AVAILABLE_STATUSES:
                    printAvailableStatuses();
                    break;
                case PRINT_AVAILABLE_DEPARTMENTS:
                    printAvailableDepartments();
                    break;
                default:
                    System.out.println("Invalid command. Please try again.\n");
            }
        }
    }

    private static void initData() {
        companyStorage.add(new Company("C001", "ITSpace", "Information Technology", "Armenia"));
        companyStorage.add(new Company("C002", "Google", "Information Technology", "USA"));
    }

}
