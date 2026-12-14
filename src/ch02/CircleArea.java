package ch02;

// 01-circle-area
public class CircleArea {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		final double PI = 3.14;
		
		double radius = 10.0;
		double circleArea = radius * radius * PI;
		double circleRound = PI * radius * 2.0;
		
		double width = 5.0;
		double height = 10.0;
		double triangleArea = (width * height) / 2.0;
		
		System.out.println("원의 면적 = " + circleArea);
		System.out.println("원의 둘레 = " + circleRound);
		System.out.println("삼각형의 면적 = " + triangleArea);
	}

}
