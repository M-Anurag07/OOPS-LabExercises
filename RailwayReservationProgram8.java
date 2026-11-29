import java.util.Scanner;
class SeatAlreadyBookedException extends Exception {
SeatAlreadyBookedException(String msg) {
super(msg);
}}
class Reservation {
boolean seats[] = new boolean[6];
 void reserveSeat(int seatNo)
 throws SeatAlreadyBookedException {
if (seatNo < 1 || seatNo > 5) {
throw new IllegalArgumentException("Invalid seat number! Enter a number from 1 to 5.");
}
if (seats[seatNo]) {
throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked!");
        }
seats[seatNo] = true;
System.out.println("Seat " + seatNo + " booked successfully!");
    }
void displayAvailableSeats() {
System.out.print("Available seats: ");
boolean found = false;
for (int i = 1; i <= 5; i++) {
if (!seats[i]) {
System.out.print(i + " ");
found = true;
}}
if (!found) {
System.out.print("None");
        }
System.out.println();
        }}
public class RailwayReservationProgram8 {
public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
Reservation r = new Reservation();
try {
while (true) {
r.displayAvailableSeats();
System.out.print("Enter seat number (1-5) or 0 to exit: ");
try {
int seatNo = sc.nextInt();
if (seatNo == 0) {
break;
}
r.reserveSeat(seatNo);
}
catch (SeatAlreadyBookedException e) {
System.out.println(e.getMessage());
}
catch (IllegalArgumentException e) {
System.out.println(e.getMessage());
                }
catch (java.util.InputMismatchException e) {
System.out.println("Incorrect input! Please enter an integer." );
sc.nextLine();
}
System.out.println();
}}
finally {
System.out.println("Transaction Completed.");
System.out.println("M Anurag"+"1WN25CS125");

sc.close();
}}}
