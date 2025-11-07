public class Main
{
    public static void main(String[] args)
    {
CAR vehicle = new CAR("X","BMW",2020,1500.00,"WHITE",10);
System.out.println("VEHICLE DETAILS:");
vehicle.CarDescription();
System.out.println("Number of Cars sold:");
vehicle.Sell(5);

System.out.println("Vehicle Details:");
System.out.println("Model:" + vehicle.getModel());
System.out.println("Brand:" + vehicle.getBrand());
System.out.println("Year:" + vehicle.getYear());
System.out.println("Price:" + vehicle.getPrice());
System.out.println("Colour:" + vehicle.getColour());
System.out.println("Quantity:"+vehicle.getQuantity());

System.out.println("Updated Vehicle Details:");
vehicle.setModel("E");
vehicle.setBrand("Mercedes");
vehicle.setYear(2021);
vehicle.setPrice(20000.00);
vehicle .setColour("brown");
vehicle.setQuantity(20);
System.out.println(" Updated Vehicle Details:");
vehicle.CarDescription();





    }
}
