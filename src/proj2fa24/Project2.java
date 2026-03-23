/**
 * <p>Title: Project#2 - RiverMayhem</p>
 *
 * <p>Description: Project2 - prompts the user for an string and parses it to instantiate a river of that size.
 * 	                           It also handles exceptions that may be thrown at it utilizing a try-catch block </p>
 *
 * @author Jesse_Connell
 */
package proj2fa24;

import javax.swing.JOptionPane;

public class Project2 {

	public static void main(String[] args) {

		int riverSize = 0; //stores the river size given by the user
		
		boolean validInput = false; // loop control variable
		
		int attempts = 0; //controls the amount of times the user may enter a number

		while (!validInput && attempts < 3) 
		{

			//stores the string that is later parsed
			String input = JOptionPane.showInputDialog(null, "Enter the size of the river (10-30):");
			
			if (input == null)
			{
				JOptionPane.showMessageDialog(null, "Exiting program.");
				System.exit(0); // terminates the program
			} 
			
			else 
				
			{
				try
				{
					riverSize = Integer.parseInt(input);
					
					if (riverSize >= 10 && riverSize <= 30) 
					{
						validInput = true; // stops the loop from repeating after valid input.
					} 
					else
					{
						JOptionPane.showMessageDialog(null, "Size must be between 10 and 30.");
						attempts++;
					}
					
				} 
				//catch block for exceptions that parseInt() might throw.
				catch (NumberFormatException e) 
				{
					JOptionPane.showMessageDialog(null, "Invalid number format. Please enter an integer.");
					attempts++;// incrementing attempt counter
				}
			}
			
			//new river is constructed and initialized with a size of riverSize
			River river1 = new River(riverSize);
			
			for (int i = 0; i < 5; i++) 
			{
	            river1.simulate();
	            
	        }
		}
	}
	/*
	// Test 1: Test the Animal class
    System.out.println("Test Case 1: Animal Class Tests");
    Animal bear1 = new Bear(true, 75.0);  // Create a male bear with strength 75
    Animal bear2 = new Bear(false, 80.0); // Create a female bear with strength 80

    System.out.println(bear1.toString()); // Expected: Male, strength 75
    System.out.println(bear2.toString()); // Expected: Female, strength 80

    // Test gender comparison
    System.out.println("Are the bears the same gender? " + bear1.isSameGender(bear2)); // Expected: false

    // Test strength comparison
    System.out.println("Is bear2 stronger than bear1? " + bear2.strongerThan(bear1)); // Expected: true

    // Increase strength of bear1 and re-test
    bear1.increaseStrength();
    System.out.println("Bear1's new strength after increase: " + bear1.toString()); // Expected: strength 75.1

    // Test 2: Test the Fish class
    System.out.println("\nTest Case 2: Fish Class Tests");
    Fish fish1 = new Fish(true, 50.0);  // Create a male fish with strength 50
    Fish fish2 = new Fish(false, 45.0); // Create a female fish with strength 45

    System.out.println(fish1.toString()); // Expected: Male, strength 50
    System.out.println(fish2.toString()); // Expected: Female, strength 45

    // Test gender and strength comparison
    System.out.println("Are the fish the same gender? " + fish1.isSameGender(fish2)); // Expected: false
    System.out.println("Is fish1 stronger than fish2? " + fish1.strongerThan(fish2)); // Expected: true

    // Test 3: Test the River class with a small simulation
    System.out.println("\nTest Case 3: River Class Tests");
    River river = new River(10); // Create a river with size 10

    System.out.println("Initial river state:");
    System.out.println(river.toString()); // Display initial river state

    System.out.println("\nSimulating river movement:");
    river.simulate(); // Simulate a round of movement and interactions

    System.out.println("River state after simulation:");
    System.out.println(river.toString()); // Display river state after simulation
    */
}

