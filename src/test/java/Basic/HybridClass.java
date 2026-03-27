package Basic;

import org.testng.annotations.Test;

public class HybridClass {
	public static void main(String[] args) {
		System.out.println("I am java main method");
	}
	
	@Test
	public void main() {
		System.out.println("I am testNg main method");
	}
	

}