
package edu.zuj.week8.task2.oop;


public class CarPark {
    private String ParkType;
    private double ParkingTime;
    private double Fees;

    public CarPark(String a, int par) {
    }

    public CarPark(String ParkType, double ParkingTime, double Fees) {
        this.ParkType = ParkType;
        this.ParkingTime = ParkingTime;
        this.Fees = Fees;
    }

    public String getParkType() {
        return ParkType;
    }

    public void setParkType(String ParkType) {
        this.ParkType = ParkType;
    }

    public double getParkingTime() {
        return ParkingTime;
    }

    public void setParkingTime(double ParkingTime) {
        this.ParkingTime = ParkingTime;
    }

    public double getFees() {
        return Fees;
    }

    public void setFees(double Fees) {
        this.Fees = Fees;
    }

    @Override
    public String toString() {
        return "carpark{" + "ParkType=" + ParkType + ", ParkingTime=" + ParkingTime + ", Fees=" + Fees + '}';
    }
    
  public double CalculateFees() {

        double Price = 0;

        if (ParkType.equals("A")) {
           Price = 3.0;
        }
        else if (ParkType.equals("B")) {
            Price = 2.0;
        }
        else if (ParkType.equals("C")) {
           Price = 1.0;
        }

        Fees = Price * ParkingTime;

        return Fees;
  }    
}
