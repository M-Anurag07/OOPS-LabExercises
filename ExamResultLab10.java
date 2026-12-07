import java.util.Scanner;
enum Result{
PASS,FAIL,ABSENT
}
class Student{
String USN,Name;
Integer Marks;
Result status;
void calculateResult(){
int m=Marks;
if(m==-1)
status=Result.ABSENT;
else if(m>=40)
status=Result.PASS;
else
status=Result.FAIL;
}
void display(){
System.out.println("\n===EXAMINATION RESULT===\n");
System.out.println("USN: "+ USN);
System.out.println("Name:"+ Name);
System.out.println("Marks:"+ Marks);
System.out.println("Result:" + status);
}}
public class ExamResultLab10{
public static void main(String[] args){
Scanner Sc=new Scanner(System.in);
Student S=new Student();
System.out.println("Enter USN:");
S.USN=Sc.nextLine();
System.out.println("Enter Name:");
S.Name=Sc.nextLine();
System.out.println("Enter Marks(-1 for absent):");
int m=Sc.nextInt();
S.Marks=m;
S.calculateResult();
S.display();
System.out.println();
System.out.println("M Anurag 1WN25CS125");
Sc.close();
}}
