// OCP Practice Exercise — starter code. Refactor this so adding a new
// customer tier never requires editing DiscountCalculator again.
// See README.md in this folder for the full task and requirements.

interface DiscountPolicy {
    double apply(double amount);
}

class RegularCustomerDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount - (amount * 0.0);
    }
}

class PremiumCustomerDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount - (amount * 0.10);
    }
}

class VipCustomerDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount){
        return amount - (amount * 0.20);
    }
}

// New Discount Logic

class StudentCustomerDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount - (amount * 0.15);
    }
}

class PricingService {
    public double calculatePrice(double amount, DiscountPolicy discountPolicy){
        return discountPolicy.apply(amount);
    }
}

public class Starter {
    public static void main(String[] args) {
        PricingService pricingService = new PricingService();
        double amount = 200.0;

        double regularPrice = pricingService.calculatePrice(amount, new RegularCustomerDiscount());
        double premiumPrice = pricingService.calculatePrice(amount, new PremiumCustomerDiscount());
        double vipPrice = pricingService.calculatePrice(amount, new VipCustomerDiscount());
        // New Discount Logic
        double studentPrice = pricingService.calculatePrice(amount, new StudentCustomerDiscount());

        System.out.println("Regular pays: " + regularPrice);
        System.out.println("Premium pays: " + premiumPrice);
        System.out.println("VIP pays: " + vipPrice);
        System.out.println("Student Pays: " + studentPrice);

        // Marketing just asked for a "student" tier at 15% off.
        // Can you add it without touching DiscountCalculator?

        // For the first example it is not possible. Because it didn't follow OCP.

        /*
            Now we have written code that follows OCP. As Marketing just asked for a "student" tier
            we should just add a new class that implements DiscountPolicy interface. No need to modify
            existing, working code.
        */
    }
}
