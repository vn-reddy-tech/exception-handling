package Kodnest;

class GraduationAgeException extends Exception {
	public GraduationAgeException(String message) {
		super(message);
	}
}

public class GraduationEligibility {
	private int age;
	
	public GraduationEligibility(int age) {
		this.age = age;
	}
	public void verifyEligibility() throws GraduationAgeException {
        if (age < 17) {
            throw new GraduationAgeException("Graduation Denied: Student must be at least 17 years old");
        } else {
            System.out.println("Graduation Approved: Welcome!");
        }
    }
	
	public static void main(String[] args) {
		GraduationEligibility student1 = new GraduationEligibility(16);
		GraduationEligibility student2 = new GraduationEligibility(19);
		
		try {
			student1.verifyEligibility();
		} catch(GraduationAgeException e) {
			System.out.println(e.getMessage());
		}
		
		try {
			student2.verifyEligibility();
		} catch(GraduationAgeException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("All Eligibility list completed");
	}
	
      
}
