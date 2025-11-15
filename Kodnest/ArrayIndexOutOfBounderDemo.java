package Kodnest;
class DataHandler {
	public void accessArrayElement() throws ArrayIndexOutOfBoundsException {
		int[] number = {1,2,4};
		int index = 5;
		System.out.println(number[index]);
	}
}

public class ArrayIndexOutOfBounderDemo {
public static void main(String[] args) {
	try {
		DataHandler handler = new DataHandler();
		handler.accessArrayElement();
	} catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("caught the main: " + e.getMessage());
	}
}
}
