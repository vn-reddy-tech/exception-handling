package Kodnest;

class MathHelper {
	public void divide(int a, int b)throws ArithmeticException{
		if (b == 0) {
			throw new ArithmeticException("Cannot divided by Zero");
		}
		System.out.println("result: " + (a/b));
	}
}

public class throwsAndthrow {
public static void main(String[] args) {
	try {
		MathHelper helper = new MathHelper();
		helper.divide(10,0);
	}catch(ArithmeticException e) {
		System.out.println("caught in main: " + e.getMessage());
	}
}
}
