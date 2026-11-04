import java.util.Scanner;

public class CorrectedCode {

    public static void main(String[] args) {
        int[][] seatingGrid = new int[3][3];
        Scanner input = new Scanner(System.in);

        System.out.println("--- Welcome to the Theater Booking System ---");
        
        boolean keepBooking = true;
        
        while (keepBooking) {
            System.out.print("Enter row (0-2): ");
            int row = input.nextInt();
            System.out.print("Enter column (0-2): ");
            int col = input.nextInt();

            // Calls the 3-parameter method
            seatingGrid = bookSeat(seatingGrid, row, col);
            System.out.println("Seat booked successfully! Current seating grid: "+ 
                "\nRow 0: " + seatingGrid[0][0] + " " + seatingGrid[0][1] + " " + seatingGrid[0][2] +
                "\nRow 1: " + seatingGrid[1][0] + " " + seatingGrid[1][1] + " " + seatingGrid[1][2] +
                "\nRow 2: " + seatingGrid[2][0] + " " + seatingGrid[2][1] + " " + seatingGrid[2][2]);
            
            //  FIX 1: Ask the user to prevent the infinite loop
            System.out.print("Do you want to book another seat? (1 for Yes, 0 for No): ");
            int choice = input.nextInt();
            if (choice == 0) {
                keepBooking = false; // Gracefully ends the code execution
            }
        }
        
        // Demonstrating the overloaded method working perfectly:
        System.out.println("\nDo you want to book the entire VIP row (row 0)? (1 for Yes, 0 for No): ");
        int vipChoice = input.nextInt();
        if (vipChoice == 1) {
            seatingGrid = bookSeat(seatingGrid, 0); // Calls the 2-parameter overloaded version!
        }
        System.out.println("Seat booked successfully! Current seating grid: "+ 
                "\nRow 0: " + seatingGrid[0][0] + " " + seatingGrid[0][1] + " " + seatingGrid[0][2] +
                "\nRow 1: " + seatingGrid[1][0] + " " + seatingGrid[1][1] + " " + seatingGrid[1][2] +
                "\nRow 2: " + seatingGrid[2][0] + " " + seatingGrid[2][1] + " " + seatingGrid[2][2]);
            
        System.out.println("System complete. Goodbye!");
        input.close();
    }

    // Version A: Books a single seat
    public static int[][] bookSeat(int[][] grid, int row, int col) {
        //  FIX 2: Corrected logic to [row][col]
        grid[row][col] = 1; 
        return grid;
    }

    // Version B: Overloaded method (Same name, different parameters!)
    // It accepts only a row index and books all seats in that row.
    public static int[][] bookSeat(int[][] grid, int targetRow) {
        for (int c = 0; c < grid[targetRow].length; c++) {
            grid[targetRow][c] = 1;
        }
        return grid;
    }
}
