import java.util.ArrayList;
import java.util.List;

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

interface OrderRepository {
    void save(String order);
}

class MySQLOrderRepository implements OrderRepository {
    @Override
    public void save(String order) {
        System.out.println("Saving order to MySQL: " + order);
    }
}

class MongoOrderRepository implements OrderRepository {
    @Override
    public void save(String order) {
        System.out.println("Saving order to MongoDB: " + order);
    }
}

class InMemoryOrderRepository implements OrderRepository {
    private final List<String> dataBase = new ArrayList<>();

    @Override
    public void save(String order) {
        System.out.println("Saving order to In-Memory DB: " + order);
        dataBase.add(order);
    }

    public List<String> getDataBase() {
        return dataBase;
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
    private final OrderRepository orderRepository;

    public OrderProcessor(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public void process(String order) {
        System.out.println("Saving order to database...");
        orderRepository.save(order);
    }
}

interface Notification {
    void notify(String dest);
}

class EmailService implements Notification {
    @Override
    public void notify(String email) {
        System.out.println("Sending email to " + email);
    }
}

class SmsService implements Notification {
    @Override
    public void notify(String number) {
        System.out.println("Sending SMS to " + number);
    }
}

class NotificationService {
    private final Notification notification;

    public NotificationService(Notification notification) {
        this.notification = notification;
    }

    public void processNotification(String dest) {
        notification.notify(dest);
    }
}

class LoggerService {
    public void logging() {
        System.out.println("Logging transaction");
    }
}

class OrderService {
    private final DiscountService discountService;
    private final PaymentService paymentService;
    private final OrderProcessor orderProcessor;
    private final NotificationService notificationService;
    private final LoggerService loggerService;

    public OrderService(DiscountService discountService,
                        PaymentService paymentService,
                        OrderProcessor orderProcessor,
                        NotificationService notificationService,
                        LoggerService loggerService) {
        this.discountService = discountService;
        this.paymentService = paymentService;
        this.orderProcessor = orderProcessor;
        this.notificationService = notificationService;
        this.loggerService = loggerService;
    }

    public void checkout(double amount, String address, String order) {
        double finalAmount = discountService.calculateDiscount(amount);
        paymentService.pay(finalAmount);
        orderProcessor.process(order);
        notificationService.processNotification(address);
        loggerService.logging();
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

class Main {
    public static void main(String[] args) {

        OrderService orderService = new OrderService(
                new DiscountService(new RegularCustomerDiscount()),
                new PaymentService(new CreditCardPayment()),
                new OrderProcessor(new MySQLOrderRepository()),
                new NotificationService(new EmailService()),
                new LoggerService());

        orderService.checkout(5000, "user@gmail.com", "#1001");

        RefundService refundService = new RefundService(new CreditCardPayment());
        refundService.refund(3000);
    }
}