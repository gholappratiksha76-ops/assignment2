package assignment2;

public class program5 {

	public static void main(String[] args) {
		
		interface Operation {
		  
		    double PI = 3.142;

		   
		    double area();
		    double volume();
		}

		
		class Circle implements Operation {
		    private double radius;

		    public Circle(double radius) {
		        this.radius = radius;
		    }

		    @Override
		    public double area() {
		        return PI * radius * radius;
		    }

		    @Override
		    public double volume() {
		        
		        return 0.0;
		    }
		}

		
		class Cylinder implements Operation {
		    private double radius;
		    private double height;

		    public Cylinder(double radius, double height) {
		        this.radius = radius;
		        this.height = height;
		    }

		    @Override
		    public double area() {
		       
		        return 2 * PI * radius * radius + 2 * PI * radius * height;
		    }

		    @Override
		    public double volume() {
		        return PI * radius * radius * height;
		    }
		}

	
		
		       
		        Circle circle = new Circle(5.0);
		        System.out.println("Circle Details:");
		        System.out.println("Radius: " + 5.0);
		        System.out.println("Area: " + circle.area());
		        System.out.println("Volume: " + circle.volume()); 
		        System.out.println();

		    
		        Cylinder cylinder = new Cylinder(3.0, 7.0);
		        System.out.println("Cylinder Details:");
		        System.out.println("Radius: " + 3.0);
		        System.out.println("Height: " + 7.0);
		        System.out.println("Area: " + cylinder.area());
		        System.out.println("Volume: " + cylinder.volume());
		    }
		}

	
