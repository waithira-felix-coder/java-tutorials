package week4;

/*
 * A simple example to demonstrate interfaces in Java.
 * Interfaces are used to achieve abstraction and multiple inheritance.
   * In this example, we have several interfaces: Sports, Football, Hockey, and Event. The HockeyDemo class implements the Hockey and Event interfaces, providing concrete implementations for the methods defined in those interfaces. The main method creates an instance of the HockeyDemo class, sets the home team, and organizes a match. This illustrates how interfaces can be used to define a contract for classes to implement specific behaviors while allowing for flexibility in how those behaviors are implemented.
 */
interface Sports {
   public void setHomeTeam(String name);
   public void setVisitingTeam(String name);
}

interface Football extends Sports {
   public void homeTeamScored(int points);
   public void visitingTeamScored(int points);
   public void endOfQuarter(int quarter);
}

interface Hockey extends Sports {
   public void homeGoalScored();
   public void visitingGoalScored();
   public void endOfPeriod(int period);
   public void overtimePeriod(int ot);
}

interface Event {
   public void organize();
}
public class HockeyDemo implements Hockey, Event {

   public void setHomeTeam(String name) {
      System.out.println("Home team: " + name);
   }

   public void setVisitingTeam(String name) {
      System.out.println("Visiting team: " + name);
   }

   public void homeGoalScored() {}

   public void visitingGoalScored() {}

   public void endOfPeriod(int period) {}

   public void overtimePeriod(int ot) {}

   public static void main(String[] args) {
      HockeyDemo hockeyDemo = new HockeyDemo();
      hockeyDemo.setHomeTeam("India");
      hockeyDemo.organize();
   }

   public void organize() {
      System.out.println("Match organized. ");
   }
}
