import java.util.Scanner;

public class BuggyCode {

    public static void main(String[] args) {
        // A 3x3 seating grid initialized to 0 (all seats empty)
        int[][] seatingGrid = new int[3][3];
        Scanner input = new Scanner(System.in);

        System.out.println("--- Welcome to the Theater Booking System ---");
        
    
        boolean keepBooking = true;
        while (keepBooking) {
            System.out.print("Enter row (0-2): ");
            int row = input.nextInt();
            System.out.print("Enter column (0-2): ");
            int col = input.nextInt();

            // Call the booking method
            bookSeat(seatingGrid, row, col);
            
            System.out.println("Seat booked successfully!");
            
        }
        
        input.close();
    }

    // Method to book a single seat
    public static void bookSeat(int[][] grid, int row, int col) {
        grid[col][row] = 1; 
    }

    
    public static void bookSeat(int[][] grid, int targetRow) {
        for (int c = 0; c < grid[targetRow].length; c++) {
            grid[targetRow][c] = 1;
        }
    }
}