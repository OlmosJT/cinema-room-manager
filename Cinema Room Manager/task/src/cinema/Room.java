package cinema;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;

public class Room {
  private final int row;
  private final int col;
  private final char[][] seats;
  private final boolean isLargeRoom;

  private int bookedSeats;
  private int income;

  public Room(int row, int col) {
    this.row = row;
    this.col = col;

    isLargeRoom = row * col > 60;

    seats = new char[row][col];
    for (char[] r : seats) {
      Arrays.fill(r, 'S');
    }
  }

  public int getTotalSeats() {
    return row * col;
  }

  public int getSeatPrice(int row, int col) {
    if (!isLargeRoom) {
      return 10;
    }

    int half = this.row / 2;

    if (row > half) {
      return 8;
    }

    return 10;
  }

  public boolean bookSeat(int row, int col) {
    if(row < 1 || row > this.row || col < 1 || col > this.col) {
      System.out.println("Wrong input");
      return false;
    }

    if(seats[row - 1][col - 1] == 'B') {
      System.out.println("That ticket has already been purchased");
      return false;
    }


    System.out.println("\nTicket price: $" + getSeatPrice(row, col));
    seats[row - 1][col - 1] = 'B';
    bookedSeats++;
    income += getSeatPrice(row, col);
    return true;
  }

  public void visualizeSeats() {
    System.out.println("\nCinema:");
    // --- PRINT COLUMN HEADERS ---
    for (int i = 0; i <= col; i++) {
      if(i == 0) {
        System.out.print("  ");
      } else {
        System.out.print(i + " ");
      }
    }

    // --- PRINT ROW HEADERS ---
    System.out.println();
    for (int i = 1; i <= row; i++) {
      System.out.print(i + " ");
      for (int j = 0; j < col; j++) {
        System.out.print(seats[i - 1][j] + " ");
      }
      System.out.println();
    }
  }

  private int getTotalIncome() {
    int totalIncome = 0;
    if(!isLargeRoom) {
      return getTotalSeats() * 10;
    }

    int half = row / 2;
    return half * col * 10 + (row - half) * col * 8;
  }


  public void visualizeStatistics() {
    System.out.println();
    System.out.println("Number of purchased tickets: " + bookedSeats);
    System.out.println("Percentage: " + calculatePercentage());
    System.out.println("Current income: $" + this.income);
    System.out.println("Total income: $" + getTotalIncome());
    System.out.println();
  }

  private String calculatePercentage() {
    int totalSeats = getTotalSeats();
    double percentage = (double) bookedSeats / totalSeats * 100;
    return String.format("%.2f", percentage) + "%";
  }
}
