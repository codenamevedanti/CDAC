package beans;

public class AlphaNmericCheckImpl  implements AlphanumericCheck {
	
	
	    public static void main(String[] args) {
	        String input = "Charlie777";

	        if (input.matches("[a-zA-Z0-9]+")) {
	            System.out.println("The string is alphanumeric.");
	        } else {
	            System.out.println("The string is NOT alphanumeric.");
	        }
	    }
	}

	


