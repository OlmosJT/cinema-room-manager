package cinema;

import java.util.Arrays;
import java.util.Scanner;

public class Cinema {



  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.println("Enter the number of rows:");
    int rows = scanner.nextInt();

    System.out.println("Enter the number of seats in each row:");
    int seats = scanner.nextInt();

    Room room = new Room(rows, seats);

    MENU menu = MENU.UNINITIALIZED;
    do {
      System.out.println();
      for (MENU menuOption : MENU.values()) {
        if (menuOption != MENU.UNINITIALIZED) {
          System.out.println(menuOption.toPrettyString());
        }
      }
      menu = MENU.fromCode(scanner.nextInt());

      switch (menu) {
        case MENU.SHOW_SEATS -> room.visualizeSeats();
        case MENU.BOOK_SEAT -> {
          while(true) {
            System.out.println("\nEnter a row number:");
            int row = scanner.nextInt();
            System.out.println("Enter a seat number in that row:");
            int seat = scanner.nextInt();
            if(room.bookSeat(row, seat)) {
              break;
            }
          }
        }
        case MENU.STATISTICS -> room.visualizeStatistics();
      }

    } while (menu != MENU.EXIT);

    scanner.close();
  }

  enum MENU {
    UNINITIALIZED(-1, "Not initialized"),
    SHOW_SEATS(1, "Show the seats"),
    BOOK_SEAT(2, "Buy a ticket"),
    STATISTICS(3, "Statistics"),
    EXIT(0, "Exit");

    private final int code;
    private final String desc;

    MENU(int code, String desc) {
      this.code = code;
      this.desc = desc;
    }

    public int getCode() {return code;}
    public String getDesc() {return desc;}

    public static MENU fromCode(int code) {
      return Arrays.stream(MENU.values()).filter(menu -> menu.getCode() == code).findFirst().orElse(UNINITIALIZED);
    }

    public String toPrettyString()  {
      return String.format("%d. %s", code, desc);
    }
  }


}