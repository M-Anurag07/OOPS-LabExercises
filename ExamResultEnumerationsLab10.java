import java.util.Scanner;
enum Result {
PASS, FAIL, ABSENT
}
class Student {
String USN;
String Name;
Integer Marks;Result status;
Student(String USN, String Name, int marks) {
this.USN = USN;
this.Name = Name;
this.Marks = marks;if (Marks == -1) {
status = Result.ABSENT;
} else if (Marks >= 40) {
status = Result.PASS;
} else {
status = Result.FAIL;
}}
void display() {
int marks = Marks;        
System.out.println("\n--- Examination Result ---");
System.out.println("USN: " + USN);
System.out.println("Name: " + Name);
if (status == Result.ABSENT) {
System.out.println("Marks: Absent");
} else {
System.out.println("Marks: " + marks);
}
System.out.println("Result Status: " + status);
   }}
public class ExamResultEnumerationsLab10 {
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
System.out.print("Enter USN: ");
String usn = sc.nextLine();
System.out.print("Enter Student Name: ");
String name = sc.nextLine();
System.out.print("Enter Marks (-1 if absent): ");
int marks = sc.nextInt();
if (marks < -1 || marks > 100) {
System.out.println("Invalid marks!");
} else {
Student s = new Student(usn, name, marks);
s.display();
}
System.out.println("M Anurag , 1WN25CS125");
sc.close();
}}