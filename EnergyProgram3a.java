abstract class EnergySource {
int sourceId;
String sourceName;
double energyGenerated;
EnergySource(int sourceId, String sourceName,double energyGenerated) {
this.sourceId = sourceId;
this.sourceName = sourceName;
this.energyGenerated = energyGenerated;
 }
abstract double calculateEfficiency();
void displayDetails() {
System.out.println("Source ID: " + sourceId);
System.out.println("Source Name: " + sourceName);
System.out.println("Energy Generated: " + energyGenerated + " kWh");
 }}
class SolarEnergy extends EnergySource {
SolarEnergy(int id, String name, double energy) {
super(id, name, energy);
}
@Override
double calculateEfficiency() {
return (energyGenerated / 5000) * 100;
}}
class WindEnergy extends EnergySource {
WindEnergy(int id, String name, double energy) {
super(id, name, energy);
}
@Override
double calculateEfficiency() {
return (energyGenerated / 8000) * 100;
}}
public class EnergyProgram3a {
public static void main(String[] args) {
EnergySource source;
source = new SolarEnergy(101, "Solar Panel", 4000);
source.displayDetails();
System.out.println("Efficiency: " + source.calculateEfficiency() + "%");
System.out.println("--------------------");
source = new WindEnergy(102, "Wind Turbine", 6000);
source.displayDetails();
System.out.println("Efficiency: " + source.calculateEfficiency() + "%");
System.out.println("M Anurag"+"1WN25CS125");

}}