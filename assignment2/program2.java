package assignment2;

public class program2 {

		    public void printFibonacciSeries(int count) {
		        int a = 0;
		        int b = 1;
		        System.out.print("Fibonacci Series (up to " + count + " terms): ");
		        for (int i = 0; i < count; i++) {
		            System.out.print(a + " ");
		            int sum = a + b;
		            a = b;
		            b = sum;
		        }
		        System.out.println();
		    }
		}
	
