package assignment2;

public class program7 {

	public static void main(String[] args) {
		abstract class Staff {
		    String name;
		    String address;

		    public Staff(String name, String address) {
		        this.name = name;
		        this.address = address;
		    }

		    public abstract double calculateSalary();

		    public void displayDetails() {
		        System.out.println("Name: " + name);
		        System.out.println("Address: " + address);
		    }
		}


	}

}
