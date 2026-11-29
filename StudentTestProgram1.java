import java.util.Scanner;
class Student {
String USN;
String Name;
void InputInfo() {
Scanner sc = new Scanner(System.in);
System.out.print("Enter USN: ");
USN = sc.nextLine();
System.out.print("Enter Name: ");
Name = sc.nextLine();
}
void displayInfo() {
System.out.println("Student Information:");
System.out.println("Student Name: "+ Name);
System.out.println("Student USN: " + USN);
}}
public class StudentTestProgram2 {
public static void main(String[] args) {
Student a = new Student();
Student b = new Student();
a.InputInfo();
b.InputInfo();
a.displayInfo();
b.displayInfo();
System.out.println("M Anurag"+"1WN25CS125");
}}
