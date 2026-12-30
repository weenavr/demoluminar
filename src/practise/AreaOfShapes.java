package practise;

public class AreaOfShapes {

	public static void main(String[] args) {
		AreaOfShapes obj =new AreaOfShapes();
		
		obj.triangle();
		
		double areaCircle=obj.circle();
		System.out.println("Area of circle = "+areaCircle);
		
		obj.square(13);
		
		int areaRect=obj.rectangle(12,9);
		System.out.println("Area of rectangle= "+ areaRect);

	}
	
	public void triangle() {
		int b=12;
		int h =10;
		double area =0.5*b*h;
		System.out.println("Area of triangle= "+ area);
	}
	
	public double circle() {
		int r=12;
	
		double area =3.14*r*r;
		return area;
	}
	
	public void square(int a) {
		
		double area =a*a;
		System.out.println("Area of square= "+ area);
	}
	
	public int rectangle(int l,int b) {
		
		int area =l*b;
		return area;
		
	}

}
