class BusReservation{
int availableseats=1;
synchronized void bookSeat(String name){
if(availableseats>0){
System.out.println(name+" is trying to book a seat");
try{
Thread.sleep(100);
}
catch(InterruptedException e){
System.out.println(e);
}
availableseats--;
System.out.println(name+" successfully booked the seat");
}
else{
System.out.println(name+" failed to book.No seats available");
}}}
class BusReservationLab9{
public static void main(String[] args){
BusReservation bus=new BusReservation();
Thread t1=new Thread(()->bus.bookSeat("Customer 1"));
Thread t2=new Thread(()->bus.bookSeat("Customer 2"));
t1.start();
t2.start();
System.out.println("M Anurag 1WN25CS125");
}}

