
package ex3;

import java.util.Date;


public class BedRoom extends Room{
    private int numberOfBeds;

    public BedRoom(int numberOfBeds, String id, String name, double baseCost, Date checkinDate, Date checkoutDate) {
        super(id, name, baseCost, checkinDate, checkoutDate);
        this.numberOfBeds = numberOfBeds;
    }

    public BedRoom() {
    }

    public int getNumberOfBeds() {
        return numberOfBeds;
    }

    public void setNumberOfBeds(int numberOfBeds) {
        this.numberOfBeds = numberOfBeds;
    }
    @Override
    public void addRoom() {
        super.addRoom();
        System.out.print("Enter number Of Beds: ");
        numberOfBeds = s.nextInt();
        s.nextLine();
    }
    @Override
    public boolean updateRoom() {
        if (super.updateRoom()) {
            System.out.print("Enter number Of Beds: ");
            numberOfBeds = s.nextInt();
            s.nextLine();
            return true;
        } else {
            return false;
        }
    }
    @Override
    public void displayDetails ( ){
        super.displayDetails();
        System.out.println("numberOfBeds: " + numberOfBeds);
    }
    @Override
    public double  calculateCost ( ){
        if(numberOfBeds >= 3){
            return getBaseCost() * 1.1;
        }else return getBaseCost();
    }
}
