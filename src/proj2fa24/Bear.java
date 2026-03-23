/**
 * <p>Title: Project#2 - RiverMayhem</p>
 *
 * <p>Description: Bear - extends the animal class and utilizes it's instance variables and methods
 * 						  to define itself </p>
 *
 * @author Jesse_Connell
 */
package proj2fa24;

public class Bear extends Animal 
{
	
	/*
	 * Parameterized constructor for the Bear class
	 * @param boolean gender, double strength
	 */
	public Bear(boolean gender, double strength)
	{
		super(gender, strength);
	}

	/*
	 *  toString()
	 *  returns a string representing the bear.
	 */
	public String toString() 
	{
        return super.toString();
	}
}

