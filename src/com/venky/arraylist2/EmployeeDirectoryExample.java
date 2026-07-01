package com.venky.arraylist2;

public class EmployeeDirectoryExample {
    public static void main(String[] args) {
        Directory directory = new Directory();
        while (true) {
            System.out.println("Employee Directory");
            System.out.println("1. Add Employee");
            System.out.println("2. Display All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");

            int choice = Integer.parseInt(IO.readln("Enter your choice: "));

            switch (choice) {
                case 1:
                    System.out.print("Enter employee name: ");
                    String name = IO.readln();
                    System.out.print("Enter employee position: ");
                    String position = IO.readln();
                    System.out.print("Enter employee salary: ");
                    double salary = Double.parseDouble(IO.readln());

                    Employee employee = new Employee(name, position, salary);
                    directory.addEmployee(employee);
                    System.out.println("Employee added successfully!");
                    break;
                case 2:
                    System.out.println("All Employees:");
                    directory.displayEmployee();
                    break;
                case 3:
                    System.out.print("Enter employee index to update: ");
                    int updateIndex = Integer.parseInt(IO.readln());

                    		System.out.print("Enter employee name: ");
                    String name1 = IO.readln();
                    System.out.print("Enter employee position: ");
                    String position1 = IO.readln();
                    System.out.print("Enter employee salary: ");
                    double salary1 = Double.parseDouble(IO.readln());

                    Employee updatedEmployee = new Employee(name1, position1, salary1);
                    directory.updateEmployee(updateIndex, updatedEmployee);
                    System.out.println("Employee updated successfully!");
                    break;
                case 4:
                    int deleteIndex = Integer.parseInt(IO.readln("Enter employee index to delete: "));

                    directory.deleteEmployee(deleteIndex);
                    System.out.println("Employee deleted successfully!");
                    break;
                    
                default : IO.println("Exit");
            }
        }
    }
}