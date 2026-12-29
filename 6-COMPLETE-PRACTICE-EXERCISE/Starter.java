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

interface PaymentMethod {
    void processPayment(double amount);
}

interface Refundable {
    void refund(double amount);
}

class CreditCardPayment implements PaymentMethod, Refundable {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing credit card: " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund processed: " + amount);
    }
}

class PayPalPayment implements PaymentMethod, Refundable {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing PayPal: " + amount);
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund processed: " + amount);
    }
}

class BankPayment implements PaymentMethod {
    @Override
    public void processPayment(double amount) {
        System.out.println("Processing bank transfer: " + amount);
    }
}

class PaymentService {
    private final PaymentMethod paymentMethod;

    public PaymentService(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void pay(double amount) {
        paymentMethod.processPayment(amount);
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
    private final Refundable refundable;

    public RefundService(Refundable refundable) {
        this.refundable = refundable;
    }

    public void refund(double amount) {
        refundable.refund(amount);
    }
}

class OrderService {
    private final DiscountService discountService;
    private final PaymentService paymentService;
    private final OrderProcessor orderProcessor = new OrderProcessor();
    private final EmailService emailService = new EmailService();
    private final LoggerService loggerService = new LoggerService();

    public OrderService(DiscountService discountService, PaymentService paymentService) {
        this.discountService = discountService;
        this.paymentService = paymentService;
    }

    void checkout(double amount, String email, String order) {
        double finalAmount = discountService.calculateDiscount(amount);
        paymentService.pay(finalAmount);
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