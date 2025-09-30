package assignment2;
import java.util.Scanner;
public class program3 {

	public static void main(String[] args) {
	

		
		class Employee {
		    int id;
		    String name;
		    double salary;

		 
		    public Employee() {
		        this.id = 0;
		        this.name = "N/A";
		        this.salary = 0.0;
		    }

		  
		    public void accept() {
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter Employee ID: ");
		        this.id = sc.nextInt();
		        sc.nextLine(); 
		        System.out.print("Enter Employee Name: ");
		        this.name = sc.nextLine();
		        System.out.print("Enter Employee Salary: ");
		        this.salary = sc.nextDouble();
		    }

		    public void display() {
		        System.out.println("Employee ID: " + id);
		        System.out.println("Employee Name: " + name);
		        System.out.println("Employee Salary: " + salary);
		    }
		}

		
		class Manager extends Employee {
		    private double bonus;

		   
		    public Manager() {
		        super(); 
		        this.bonus = 0.0;
		    }

		   
		    @Override
		    public void accept() {
		        super.accept(); 
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter Manager Bonus: ");
		        this.bonus = sc.nextDouble();
		    }

		    
		    @Override
		    public void display() {
		        super.display(); 
		        System.out.println("Manager Bonus: " + bonus);
		        System.out.println("Total Salary (Salary + Bonus): " + (salary + bonus));
		    }

		  
		    public double getTotalSalary() {
		        return salary + bonus;
		    }
		}

		
		
		        Scanner sc = new Scanner(System.in);
		        System.out.print("Enter the number of Managers to create: ");
		        int n = sc.nextInt();

		        Manager[] managers = new Manager[n];
		        Manager maxSalaryManager = null;
		        double maxTotalSalary = -1;

		        
		        for (int i = 0; i < n; i++) {
		            System.out.println("\nEnter details for Manager " + (i + 1) + ":");
		            managers[i] = new Manager();
		            managers[i].accept();

		           
		            if (managers[i].getTotalSalary() > maxTotalSalary) {
		                maxTotalSalary = managers[i].getTotalSalary();
		                maxSalaryManager = managers[i];
		            }
		        }

		        
		        System.out.println("\n------------------------------------");
		        System.out.println("Manager with the Maximum Total Salary:");
		        if (maxSalaryManager != null) {
		            maxSalaryManager.display();
		        } else {
		            System.out.println("No managers were entered.");
		        }

		        sc.close();
		    }
		}
	
