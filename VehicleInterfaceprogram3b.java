interface ParkingCharge {
double calculateCharge();
void displayParkingDetails();
}
abstract class VehicleParking implements ParkingCharge {
String vehicleNumber;
String vehicleType;
int parkingHours;
VehicleParking(String vehicleNumber, String vehicleType,
int parkingHours) {
this.vehicleNumber = vehicleNumber;
this.vehicleType = vehicleType;
this.parkingHours = parkingHours;
    }
public void displayParkingDetails() {
System.out.println("Vehicle Number: " + vehicleNumber);
System.out.println("Vehicle Type: " + vehicleType);
System.out.println("Parking Hours: " + parkingHours);
  System.out.println("Total Parking Charge: Rs. "
                           + calculateCharge());
                            }}
class TwoWheeler extends VehicleParking {
TwoWheeler(String number, int hours) {
 super(number, "Two Wheeler", hours);
    }
@Override
 public double calculateCharge() {
 if (parkingHours <= 2) {
return parkingHours * 20;
 } else {
return (2 * 20) + ((parkingHours - 2) * 10);
 }}}
class FourWheeler extends VehicleParking {
FourWheeler(String number, int hours) {
 super(number, "Four Wheeler", hours);
 }
 @Override
public double calculateCharge() {
if (parkingHours <= 2) {
return parkingHours * 50;
} else {
return (2 * 50) + ((parkingHours - 2) * 30);
}}}
public class VehicleInterfaceprogram3b {
 public static void main(String[] args) {
ParkingCharge p;
 p = new TwoWheeler("KA01AB1234", 5);
 p.displayParkingDetails();
 System.out.println("--------------------");
 p = new FourWheeler("KA03CD5678", 5);
 p.displayParkingDetails();
 System.out.println("M Anurag"+"1WN25CS125");

 }}
