package Kodnest;

public class multipleCatch {
    public static void main(String[] args) {
		String[] Numbers = {"10","20", "thirty", "40"};
		int sum = 0;
		
		for(String num : Numbers) {
			try {
				sum += Integer.parseInt(num);
			} catch(NumberFormatException e) {
				System.out.println("Invalid number format of Input: " + num);
			} catch(NullPointerException e) {
				System.out.println("Encountered a nul value");
			}
			
		}
		
		System.out.println("Total sum: " + sum);
	}
}
