package ch04;

// 02-StaticSample
class StaticSample {	
	public int n;
	public static int m;
	public void g() {
		m = 20;
		//System.out.println(n + ": " + m);
	}
	public void h() {
		m = 30;
		//System.out.println(n + ": " + m);
	}
	public static void f() {
		m = 5;
		//System.out.println(m);
	}
}

public class Ex {
	public static void main(String[] args) {
		StaticSample s1, s2;
		s1 = new StaticSample();
		s1.n = 5;
		s1.g();
		s1.m = 50;
		s2 = new StaticSample();
		s2.n = 8;
		s2.h();
		s2.f();
		System.out.println(s1.m);
		
		StaticSample.m = 10;
		StaticSample s3;
		s3 = new StaticSample();
		System.out.println(s3.m);
		s3.f();
		StaticSample.f();
		System.out.println(s3.m);
		System.out.println(StaticSample.m);
	}
}
