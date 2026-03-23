package week4;
/* 
 * A simple example to demonstrate enums in Java.
 * Enums are a special type of class that represents a fixed set of constants. In this example, we have an enum "WEEKDAY" that represents the days of the week. Each day is an instance of the enum and has a description associated with it. The enum provides a way to define a closed set of values and ensures type safety.
 
*/

// create the enum
enum WEEKDAY {
	
	// create values of enum
	MONDAY("Day 1"),
	TUESDAY("Day 2"),
	WEDNESDAY("Day 3"),
	THRUSDAY("Day 4"),
	FRIDAY("Day 5"),
	SATURDAY("Day 6"),
	SUNDAY("Day 7");
	
	private final String description;
	// private construtor to set default value
	private WEEKDAY(String description) {
		this.description = description;
	}
	// getter method to get the description
	public String getDescription () {
		return this.description;
	}
}
public class Enum {
   public static void main(String[] args) { 
	   System.out.println(WEEKDAY.MONDAY.getDescription());
	   System.out.println(WEEKDAY.MONDAY);
   }
}