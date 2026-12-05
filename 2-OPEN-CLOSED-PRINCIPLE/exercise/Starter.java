// OCP Practice Exercise — starter code. Refactor this so adding a new
// customer tier never requires editing DiscountCalculator again.
// See README.md in this folder for the full task and requirements.

interface DiscountCalculator {
    public double getDiscount(double amount);
}
class RegularCustomer implements DiscountCalculator{
    public double getDiscount(double amount){
        return amount;
    }
}
class PremiumCustomer implements DiscountCalculator{
    public double getDiscount(double amount){
        return amount - (amount * 0.10);
    }
}
class VipCustomer implements DiscountCalculator{
    public double getDiscount(double amount){
        return amount - (amount * 0.20);
    }
}
class StudentDiscount implements DiscountCalculator{
    public double getDiscount(double amount){
        return amount - (amount * 0.15);
    }
}


public class Starter {
    public static void main(String[] args) {

        double amount = 200.0;

        DiscountCalculator regular = new RegularCustomer();
        System.out.println("Regular pays: " + regular.getDiscount(amount));

        DiscountCalculator premium = new PremiumCustomer();
        System.out.println("Premium pays: " + premium.getDiscount(amount));

        DiscountCalculator vip = new VipCustomer();
        System.out.println("VIP pays: " + vip.getDiscount(amount));

        DiscountCalculator student = new StudentDiscount();
        System.out.println("Student pays: " + student.getDiscount(amount));


        // Marketing just asked for a "student" tier at 15% off.
        // Can you add it without touching DiscountCalculator?
    }
}
