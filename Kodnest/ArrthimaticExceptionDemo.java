package Kodnest;

class MathOperations {
	public void performDivision() {
		try {
			int result = 10/0;
			System.out.println("Result: " + result);
		} catch(ArithmeticException e) {
			System.out.println("Oops you can not divided by the zero");
		}
	}
}


public class ArrthimaticExceptionDemo {
       public static void main(String[] args) {
		MathOperations math = new MathOperations();
		math.performDivision();
	}
}
