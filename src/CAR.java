import javax.swing.*;
import java.util.Objects;

class CAR
{
   private String model;
   private String brand;
   private int  year;
   private double  price;
   private String colour;
   private int quantity;

   public CAR(String model,String brand,int year,double price,String colour,int quantity)
   {
      this.model=model;
      this.brand=brand;
      this.year=year;
      this.price=price;
      this.colour=colour;
      this.quantity=quantity;
   }
   public String getModel()
   {
       return model;
   }
   public void setModel(String model)
   {
       this.model = model;
   }
    public String getBrand()
    {
        return brand;
    }
    public void setBrand(String brand)
    {
        this.brand = brand;
    }
    public int getYear()
    {
        return year;
    }
    public void setYear(int year)
    {
        this.year = year;
    }
    public double getPrice()
    {
        return price;
    }
    public void setPrice(double price)
    {
        this.price = price;
    }
    public String getColour()
    {
        return colour;
    }
    public void setColour(String colour)
    {
        this.colour = colour;
    }
    public int getQuantity()
    {
        return quantity;
    }
    public void setQuantity(int quantity)
    {
        this.quantity = quantity;
    }
    public void Delivery(int order)
    {
        if (order > 0)
        {
        this.quantity = quantity + order;
        System.out.println("The number of cars delivered" + order);
        System.out.println("Quantity remaining" + this.quantity);
        }
        else
        {
            System.out.println("Insufficient order in Stock");
        }
    }
    public void Sell(int order)
    {
        if (order > 0 && order <= this.quantity) {
            this.quantity = quantity - order;
            System.out.println("The number of cars sold: " + order);
            System.out.println("Cars remaining " + this.quantity);
        } else {
            System.out.println("Insufficient order in Stock");
        }
    }

        public void CarDescription()
        {
            System.out.println("Model: " + model);
            System.out.println("Brand: " + brand);
            System.out.println("Year: " + year);
            System.out.println("Price: " + price);
            System.out.println("Colour: " + colour);
            System.out.println("Quantity: " + quantity);
        }
    }

