/**
 * <p>Title: Project#2 - RiverMayhem</p>
 *
 * <p>Description: River- has the properties that simulate a river containing animals that may interact
 * 						  in different ways.
 *  </p>
 *
 * @author Jesse_Connell
 */
package proj2fa24;

import java.util.Random;

public class River 
{
	private Animal[] aniArray; //declaration of an array can hold a reference to an array of the animal class

	/**
	 * River() – creates an instance of the river class and assigns animals to a random
	 * 			 spot on an array based on a random number generator.
	 * @param int size
	 */
	public River(int size) 
	 {
		
		Random rng = new Random(); //random gen object
        aniArray = new Animal[size]; // Initialize the river with the specified size
        
        int numAnimals = size / 2; // Number of animals to populate (half the river size)

        for (int i = 0; i < numAnimals; i++) 
        {
            Animal newAnimal;
            
            if (rng.nextBoolean()) 
            {
                // Create a Bear with random gender and strength
                newAnimal = new Bear(rng.nextBoolean(), rng.nextDouble() * 100.0);
            }
            else 
            {
                // Create a Fish with random gender and strength
                newAnimal = new Fish(rng.nextBoolean(), rng.nextDouble() * 100.0);
            }
            addAnimal(newAnimal); // Place the new animal in a random empty spot
        }
	}

	/*
	 * addAnimal()
	 * adds animal to random position in the river if the position is empty
	 * @param Animal theAnaimal
	 */
	private void addAnimal(Animal theAnimal) 
	{
		Random rng = new Random();// random gen object

		int position; //represents the position in the river

		//inserts theAnimal in the first empty position
		do 
		{
			position = rng.nextInt(aniArray.length);

		} 
		while (aniArray[position] != null);

		aniArray[position] = theAnimal;
	}

	/*
	 * simulate()
	 * Simulates the movement and interactions of animals in the river based on a random number generator
	 */
	public void simulate() 
	{
	    Random rng = new Random();// random gen onject

	    for (int i = 0; i < aniArray.length; i++) 
	    {
	    	//temporary holder for current animal
	        Animal current = aniArray[i];
	        
	        if (current != null) 
	        {
	            // Determine where to move: -1 (back), +1 (forward), or 0 (stay)
	            int moveDirection = rng.nextInt(3) - 1;
	            int newPosition = i + moveDirection;

	            // Make sure the new position is valid and in bounds
	            if (newPosition >= 0 && newPosition < aniArray.length) 
	            {
	            	//temporary holder for target
	                Animal target = aniArray[newPosition];

	                if (target == null) 
	                {
	                    // Move to the new empty spot
	                    aniArray[newPosition] = current;
	                    aniArray[i] = null;
	                    
	                    System.out.println("The animal is moving:");
	                    System.out.println(toString());
	                }
	               
	                else if (current.getClass() == target.getClass()) 
	                {
	                    // Same-type interaction
	                	Animal baby;
	                    if (!current.isSameGender(target)) 
	                    {
	                    
	                        // Different gender, reproduce
	                    	if (current instanceof Bear) 
	                    	{
	                    	    baby = new Bear(rng.nextBoolean(), rng.nextDouble() * 100.0);  // Create a new Bear
	                    	    
	                    	    for(int j =0; j < aniArray.length;j++)
		                    	{
		                    		if(aniArray[j] == null)
		                    		{
		                    			aniArray[j] = baby;
		                    		}
		                    	}
	                    	}
	                    	else if (current instanceof Fish) 
	                    	{
	                    	    baby = new Fish(rng.nextBoolean(), rng.nextDouble() * 100.0);  // Create a new Fish
	                    	    
	                    	    for(int j =0; j < aniArray.length;j++)
		                    	{
		                    		if(aniArray[j] == null)
		                    		{
		                    			aniArray[j] = baby;
		                    			System.out.println("A new " + baby.getClass().getSimpleName() + " was born:");
		                    		}
		                    	}
	                    	}
	                    	
	                    	  System.out.println(toString());
	                    } 
	                    else 
	                    {
	                        // compare strength
	                        if (current.strongerThan(target))
	                        {
	                            // Current animal wins, target dies
	                            current.increaseStrength();
	                            aniArray[newPosition] = current; // Move current to new position
	                            System.out.println("The moving animal has won and gained strength:");
	                            System.out.println(toString());
	                        }
	                        else 
	                        {
	                            // Target animal wins, current dies
	                            target.increaseStrength();
	                            System.out.println("The moving animal has died and it's foe gained strength:");
	                            System.out.println(toString());
	                        }
	                        aniArray[i] = null; // Current animal is removed
	                        System.out.println(toString());
	                    }
	                } 
	                else 
	                {
	                    // Different type interaction (bear vs fish)
	                    if (current instanceof Bear && target instanceof Fish) 
	                    {
	                        // Bear eats fish
	                        aniArray[newPosition] = current;
	                        aniArray[i] = null;
                            System.out.println("The bear moved and ate the fish:");
	                        System.out.println(toString());
	                    } 
	                    else if (current instanceof Fish && target instanceof Bear) 
	                    {
	                        // Fish moves to another spot (bear stays)
	                        aniArray[i] = null;
                            System.out.println("The fish met it's doom:");
	                        System.out.println(toString());
	                    }
	                }
	            }
	        }
	    }
	}


	/**
	 * toString – returns a string based on an array of animals.
	 * @param none
	 * @return returns an string.
	 */
	public String toString() 
	{
	    String string = "";

	    for (int i = 0; i < aniArray.length; i++) 
	    {
	        if (aniArray[i] == null) 
	        {
	            string += "Slot " + (i + 1) + ": Empty\n\n";
	        } 
	        else 
	        {
	            string += "Slot " + (i + 1) + ":\n" + aniArray[i].toString() + "\n";
	        }
	    }

	    return string;
	}
}
