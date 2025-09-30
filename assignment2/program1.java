package assignment2;

public class program1 {

	public static void main(String[] args) {
		
		class Point {
		    protected int x, y; 

		    
		    public Point() {
		        this.x = 0;
		        this.y = 0;
		    }

		    
		    public Point(int x, int y) {
		        this.x = x;
		        this.y = y;
		    }

		    
		    public void display() {
		        System.out.println("Point: (" + x + ", " + y + ")");
		    }
		}

		
		class ColorPoint extends Point {
		    private String color; 

		    
		    public ColorPoint() {
		        super(); 
		        this.color = "No Color";
		    }

		    
		    public ColorPoint(int x, int y, String color) {
		        super(x, y); 
		        this.color = color;
		    }

		   
		    @Override
		    public void display() {
		        System.out.println("ColorPoint: (" + x + ", " + y + ") - Color: " + color);
		    }
		}

		
		class Point3D extends Point {
		    private int z; 

		
		    public Point3D() {
		        super(); 
		        this.z = 0;
		    }

		   
		    public Point3D(int x, int y, int z) {
		        super(x, y);
		        this.z = z;
		    }

		    
		    @Override
		    public void display() {
		        System.out.println("Point3D: (" + x + ", " + y + ", " + z + ")");
		    }
		}

		
		
		        
		        Point p1 = new Point(); 
		        Point p2 = new Point(10, 20); 

		        
		        ColorPoint cp1 = new ColorPoint(); 
		        ColorPoint cp2 = new ColorPoint(5, 5, "Red"); 

		        Point3D p3d1 = new Point3D(); 
		        Point3D p3d2 = new Point3D(1, 2, 3); 
		       
		        p1.display();
		        p2.display();
		        cp1.display();
		        cp2.display();
		        p3d1.display();
		        p3d2.display();
		    }
		}

		

