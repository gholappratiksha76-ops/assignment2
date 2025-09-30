package assignment2;

public class program6 {

	public static void main(String[] args) {
		
		class Employee {
		    String name;
		    double salary;

		    
		    public Employee(String name, double salary) {
		        this.name = name;
		        this.salary = salary;
		    }

		    
		    public void displayEmployeeDetails() {
		        System.out.println("Employee Name: " + name);
		        System.out.println("Employee Salary: " + salary);
		    }
		}

		
		class Developer extends Employee {
		    String projectName;

		    
		    public Developer(String name, double salary, String projectName) {
		        super(name, salary); 
		        this.projectName = projectName;
		    }

		   
		    public void displayDeveloperDetails() {
		        super.displayEmployeeDetails(); 
		        System.out.println("Project Name: " + projectName);
		    }
		}

		// Programmer.java - Sub-class of Developer
		class Programmer extends Developer {
		    String proglanguage;

		    // Constructor for Programmer
		    public Programmer(String name, double salary, String projectName, String proglanguage) {
		        super(name, salary, projectName); // Call the superclass constructor
		        this.proglanguage = proglanguage;
		    }

		    // Method to display Programmer details
		    public void displayProgrammerDetails() {
		        super.displayDeveloperDetails(); // Call superclass method
		        System.out.println("Programming Language: " + proglanguage);
		    }
		}

		
		
		       
		        Developer dev1 = new Developer("Alice Smith", 75000.00, "E-commerce Platform");

		       
		        System.out.println("Developer Details:");
		        dev1.displayDeveloperDetails();

		        System.out.println("\n--------------------\n");

		       
		        Programmer prog1 = new Programmer("Bob Johnson", 85000.00, "Mobile App", "Java");

		      
		        System.out.println("Programmer Details:");
		        prog1.displayProgrammerDetails();
		    }
		}

	