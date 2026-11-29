class Book {
int bookID;
String title;
String author;
int price;
static int totalBooks = 0;
Book(int ID, String t, String a,int p) {
bookID = ID;
title = t;
author = a;
price = p;
totalBooks++;
    }
void display() {
System.out.println("Book Information");
System.out.println("Book ID: " + bookID);
System.out.println("Title: " + title);
System.out.println("Author: " + author);
System.out.println("Price: " + price);
}
void search(int id) {
if (bookID == id){
System.out.println("Book Found");
display(); }
else{
System.out.println("Book not found");
}}
void search(String title) {
if (this.title.equalsIgnoreCase(title)){
System.out.println("Book Found");
display();
}
else{
System.out.println("Book Not Found");
}}
Book costlier(Book b) {
if (this.price > b.price)
return this;
else
return b;
}}
public class BookTestProgram2 {
public static void main(String[] args) {
Book b1 = new Book(101, "Java", "James Gosling", 500);
Book b2 = new Book(102, "Python", "Guido van Rossum", 700);
Book b3 = new Book(103, "C Programming", "Dennis Ritchie", 600);
b1.display();
b2.display();
b3.display();
b1.search(101);
b2.search("Python");
b1.search(100);
b2.search("ÄI");
Book costly = b1.costlier(b2);
costly.display();
System.out.println("Total Books: " + Book.totalBooks);
System.out.println("M Anurag"+"1WN25CS125");
}}
