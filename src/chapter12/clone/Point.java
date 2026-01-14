package chapter12.clone;

public class Point {
	
	@Override
	public String toString() {
		return "Point [x=" + x + ", y=" + y + "]";
	}


	int x;
	int y;
	
	
	public Point(int x, int y) {
		this.x = x;
		this.y = y;
	}
	
	

}
