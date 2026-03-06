public class Customer {
    private String customerID;
    private String customerName;
//    private String customerAddress;
//    private String customerEmail;
//    private String customerPhone;

    public Customer(String customerID, String customerName) {
        this.customerID = customerID;
        this.customerName = customerName;
//        this.customerAddress = customerAddress;
//        this.customerEmail = customerEmail;
//        this.customerPhone = customerPhone;
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getCustomerName() {
        return customerName;
    }

//    public String getCustomerAddress() {
//        return customerAddress;
//    }
//    public String getCustomerEmail() {
//        return customerEmail;
//    }
//    public String getCustomerPhone() {
//        return customerPhone;
//    }


}
