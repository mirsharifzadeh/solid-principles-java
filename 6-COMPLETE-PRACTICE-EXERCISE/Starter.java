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
    public double apply(double amount) {
        return amount - (amount * 0.20);
    }
}

class StudentCustomerDiscount implements DiscountPolicy {
    @Override
    public double apply(double amount) {
        return amount - (amount * 0.15);
    }
}

class DiscountService {
    private final DiscountPolicy discountPolicy;

    public DiscountService(DiscountPolicy discountPolicy) {
        this.discountPolicy = discountPolicy;
    }

    public double calculateDiscount(double amount) {
        return discountPolicy.apply(amount);
    }
}

class PaymentService {
    public void pay(String paymentType, double amount) {
        if (paymentType.equals("credit")) {
            System.out.println("Processing credit card: " + amount);
        } else if (paymentType.equals("paypal")) {
            System.out.println("Processing PayPal: " + amount);
        } else if (paymentType.equals("bank")) {
            System.out.println("Processing bank transfer: " + amount);
        }
    }
}

class OrderProcessor {
    public void process(String order) {
        System.out.println("Saving order to database: " + order);
    }
}

class EmailService {
    public void notify(String email) {
        System.out.println("Sending email to " + email);
    }
}

class LoggerService {
    public void logging() {
        System.out.println("Logging transaction");
    }
}

class RefundService {
    public void refund(String paymentType, double amount) {
        if (paymentType.equals("credit") || paymentType.equals("paypal")) {
            System.out.println("Refund processed: " + amount);
        } else {
            throw new RuntimeException("Refund not supported");
        }
    }
}

class OrderService {
    private final DiscountService discountService;
    private final PaymentService paymentService = new PaymentService();
    private final OrderProcessor orderProcessor = new OrderProcessor();
    private final EmailService emailService = new EmailService();
    private final LoggerService loggerService = new LoggerService();

    public OrderService(DiscountService discountService) {
        this.discountService = discountService;
    }

    void checkout(String paymentType, double amount, String email, String order) {
        double finalAmount = discountService.calculateDiscount(amount);
        paymentService.pay(paymentType, finalAmount);
        orderProcessor.process(order);
        emailService.notify(email);
        loggerService.logging();
    }

    void refund(String paymentType, double amount) {
        if(paymentType.equals("credit") || paymentType.equals("paypal")) {
            System.out.println("Refund processed");
        } else {
            throw new RuntimeException("Refund not supported");
        }
    }
}