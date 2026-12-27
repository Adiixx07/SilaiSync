package models;
// Customer is Person Child Class(Use of Inheritance)
public class Customer extends Person
{
    //Address is specific for just Customer class
    private String address;

    // Initializes customer details and inherited Person attributes
    public Customer(String id,String name,String phone, String address)
    {
        //Inherited Attributes using super keyword
        super(id, name, phone);
        this.address=address;
    }

    //Setter & Getter
    public void setAddress(String address)
    {
        this.address=address;
    }
    public String getAddress()
    {
        return address;
    }

    // Returns the customer's role and details
    @Override
    public String getRoleDetails()
    {
        return "Customer Details: "+
                "\nCustomer ID: "+ getId() +
                "\nCustomer Name: "+ getName()+
                "\nCustomer Phone: "+ getPhone() +
                "\nCustomer Address: "+address;
    }
}
