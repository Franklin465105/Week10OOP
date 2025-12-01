package ie.atu.week10;
public class Main {
    public static void main(String[] args) {
        PreferredCustomer part3Customer = new PreferredCustomer("Franklin","Ireland","0249829432",1002,false,0,0);
        Customer customer = new Customer("Alice Smith","1 High Street", "0851234567", 1001, true);
        System.out.println(customer);
        System.out.println(part3Customer);
        PreferredCustomer pc = new PreferredCustomer();
        pc.setName("Jamie Customer");
        pc.setAddress("6 House Lane");
        pc.setPhoneNumber("0874433212");
        pc.setCustomerNumber(2001);
        pc.setMailingList(true);
        pc.addLoyaltyPoints(700);
        System.out.println(pc);
        pc.addLoyaltyPoints(800);
        System.out.println(pc);
    }
}
