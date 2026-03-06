
public class Car {
   private String CarId;
    private String Brand;
    private String Model;
    private double BasePrice;
    private boolean isAvailability;

 public Car(String carId, String Brand, String Model, double BasePrice, boolean isAvailability ) {
     this.CarId = CarId;
    this.Brand = Brand;
    this.Model = Model;
    this.BasePrice = BasePrice;
    this.isAvailability = isAvailability;
}


    public String getCarId() {
    return CarId;
}
public String getBrand() {
    return Brand;
}
public String getModel() {
    return Model;
}
public double getBasePrice() {
    return BasePrice;
}

public boolean isAvailability() {
    return isAvailability;
}
public void rent()
{

    isAvailability = false;
}
public void returnCar()
{
     isAvailability = true;
}
public double calculatePrice(int rentalDays)
{

    return this.BasePrice * rentalDays;
}
}

