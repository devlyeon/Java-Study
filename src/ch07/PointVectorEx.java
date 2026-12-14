package ch07;

import java.util.Vector;

public class PointVectorEx {
	
	public class Point {
		private int x, y;
		public Point(int x, int y) {
			this.x = x;
			this.y = y;
		}
		
		public String toString() {
			return "(" + x + "," + y + ")";
		}
	}

	public static void main(String[] args) {
		Vector<Point> v = new Vector<Point>();
		
		// v.add(new Point(2, 3));
		// v.add(new Point(-5, 20));
		// v.add(new Point(30, -8));
		
		// v.remove(1);
	}

}
