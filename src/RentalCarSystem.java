public class RentalCarSystem {
    private List <Car> car;
    private List <Customer> customer;
    private List <Rental> Rental;

 class RentalCarSystem(){
    Car = new ArrayList<>();
    Customer = new ArrayList<>();
    Rental = new ArrayList<>();
 }
}
 public void addCar(Car newcar){

    Car.add(newcar);
 }
 public void  addCustomer(Customer newCustomer){
       Customer.add(newCustomer);
 }
 public void rentcar(Car car,Customer customer.int rentalDays){
     if(car.isAvailability()){
         car.rent();
         Rental.add(new Rental(car,customer,rentalDays));

     }else{
         System.out.println("Car is not available for rent");
     }
 }


    public void returnCar(Car car){
          Rental rentalToRemove = null;
          for( Rental rental: rental)
          {
              if( rental.getcar == car)
              {
                  rentaltoRemove = rental;
                  break;
              }
              if(rentalToRemove != null ){
                  rental.remove(rentalToRemove);
                  car.returnCar();

              }else{
                  System.out.println("Car is not available for rent");
              }
          }
    }

