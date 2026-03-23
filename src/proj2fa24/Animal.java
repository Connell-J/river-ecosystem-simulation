/**
 * <p>Title: Project#2 - RiverMayhem</p>
 *
 * <p>Description: Animal Class - defines base properties that are common to
 * 	  animals which may be extended to create subclasses </p>
 *
 * @author Jesse_Connell
 */
package proj2fa24;

public class Animal 
{

	private boolean gender; // stores the gender as a boolean
	private double strength; // stores the strength of the animal

	/*
	 * Animal()
	 * Parameterized constructor for the Animal class
	 * @param boolean gender , double strength
	 */
	public Animal(boolean gender, double strength)
	{
		this.gender  = gender;
		this.strength = strength;
	}

	/*
	 * isSameGender()
	 * compares the gender of two instances of type animal
	 * @param Animal otherAnimal
	 */
	public boolean isSameGender(Animal otherAnimal) 
	{
		return this.gender == otherAnimal.gender;
	}

	/*
	 * strongerThan()
	 * compares the strength of two instances of type animal
	 * @param Animal otherAnimal
	 */
	public boolean strongerThan(Animal otherAnimal) 
	{
		return this.strength > otherAnimal.strength;
	}

	/*
	 * increaseStrength()
	 * increases the strength of the animal by 0.1
	 */
	public void increaseStrength() 
	{
		this.strength += 0.1;
	}

	/*
	 *  toString()
	 *  returns a string representing the animal and its type type.
	 */
	public String toString()
	{
		//if statement for gender, T for Male, F for Female.
		if(this.gender == true)
		{
		 return "Type: " + getClass().getSimpleName() + "\nGender: Male" + "\nStrength: " + strength + "\n";
	}
		else {
			 return "Type: " + getClass().getSimpleName() + "\nGender: Female" + "\nStrength: " + strength + "\n";

		}
}
}
