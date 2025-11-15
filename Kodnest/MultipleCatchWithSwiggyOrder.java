package Kodnest;

class PaymentFailedException extends Exception {
	public PaymentFailedException(String message) {
		super(message);
	}
}

class DeliveryException extends Exception{
	public DeliveryException(String message) {
		super(message);
	}
}

public class MultipleCatchWithSwiggyOrder {
	public static void main(String[] args) {
		String[] orders = {"order1", "order2", "order3", "order4"};
		for(String order: orders) {
			try {
				processOrder(order);
			}
			catch(PaymentFailedException e) {
				System.out.println("Payment Failed for " + order + ": " + e.getMessage());
			}
			catch(DeliveryException e) {
				System.out.println("Delivery Failed for " + order + ": " + e.getMessage());;
			}
			catch(Exception e) {
				System.out.println("Something went wrong with " + order + ": " + e.getMessage());
			}
		}
		System.out.println("All orders have been processed. Enjoy your food");
	}
	
	public static void processOrder(String order) throws PaymentFailedException,DeliveryException {
		if(order.equals("order2")) {
			throw new PaymentFailedException("Your card was declined");
		}
		else if(order.equals("order3")){
			throw new DeliveryException("Delivery Address is not found");
		}
		else if(order.equals("order4")) {
			throw new NullPointerException("Order Details are missing");
		}
		else {
			System.out.println(order + "processed Successfully!");
		}
	}

}
