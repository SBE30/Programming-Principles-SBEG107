
public class EnumExplanation {
  
enum Level {
  LOW,
  MEDIUM,
  HIGH
}
    public static void main(String[] args) throws Exception {
        //.values() returns an array containing all of the values of the enum in the order they are declared.
        for (Level myVar : Level.values()) {
            System.out.println(myVar);
        }

        //.valueOf() returns the enum constant of the specified enum type with the specified name.
        // usage If you get the string from a user, you can convert it to the enum like this:
        String input = "MEDIUM";

        // Convert String to Enum constant
        Level myLevel = Level.valueOf(input);

        switch (myLevel) {
            case LOW:
                System.out.println("Low level");
                break;
            case MEDIUM:
                System.out.println("Medium level");
                break;
            case HIGH:
                System.out.println("High level");
                break;
        }
        // .equals() method is used to compare the enum constant with another object for equality.
        if (myLevel.equals(Level.MEDIUM)) {
            System.out.println("The level is MEDIUM");
        } else if(myLevel.equals(Level.LOW)) {
            System.out.println("The level is LOW");
        } else {
            System.out.println("The level is HIGH");
        }
        //.ordinal() method returns the ordinal (position) of the enum constant in its enum declaration, where the initial constant is assigned an ordinal of zero.

        System.out.println("The ordinal of the selected level is: " + myLevel.ordinal());


    }
    
}
