interface PaymentMethod { public void payment(double amount); }

interface RefundablePayment { public void refund(double amount); }

interface DiscountPolicy { public double calculateDiscount(double amount); }

interface OrderRepository { public void saveOrder(); }

interface NotificationService { public void sendEmail(String email); }

interface Logger { public void logTransaction(); }

interface PaymentService { public void processPayment(double processAmount); }

class CreditCardPayment implements PaymentMethod, RefundablePayment {
    @Override
    public void payment(double amount) {
        System.out.println("Processing credit card");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund processed" + amount);
    }
}

class PayPalPayment implements PaymentMethod, RefundablePayment {
    @Override
    public void payment(double amount) {
        System.out.println("Processing PayPal");
    }

    @Override
    public void refund(double amount) {
        System.out.println("Refund processed" + amount);
    }
}

class BankPayment implements PaymentMethod {
    @Override
    public void payment(double amount) {
        System.out.println("Processing bank transfer");
    }
}

class CryptoPayment implements PaymentMethod {
    @Override
    public void payment(double amount) {
        System.out.println("Processing crypto");
    }
}

class DefaultPaymentService implements PaymentService {
    PaymentMethod paymentMethod;

    DefaultPaymentService(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    @Override
    public void processPayment(double processAmount) {
        this.paymentMethod.payment(processAmount);
        System.out.println("Payment processed with " + processAmount + "$");
    }
}

class DatabaseOrderRepository implements OrderRepository {
    @Override
    public void saveOrder() {
        System.out.println("Saving order to database");
    }
}

class EmailService implements NotificationService {
    @Override
    public void sendEmail(String email) {
        System.out.println("Sending email to " + email);
    }
}

class LoggerService implements Logger {
    @Override
    public void logTransaction() {
        System.out.println("Logging transaction");
    }
}

class DiscountService implements DiscountPolicy {
    @Override
    public double calculateDiscount(double amount) {
        if (amount > 1000) {
            amount = amount * 0.9;
            System.out.println("Discounted amount is: " + amount);
            return amount;
        } else {
            System.out.println("There is not any discount for this amount");
            return amount;
        }
    }
}

class OrderService {

    private final PaymentService paymentService;
    private final OrderRepository orderRepository;
    private final NotificationService notificationService;
    private final Logger logger;
    private final DiscountPolicy discountPolicy;

    OrderService(
            PaymentService paymentService,
            OrderRepository orderRepository,
            NotificationService notificationService,
            Logger logger,
            DiscountPolicy discountPolicy) {

        this.paymentService = paymentService;
        this.orderRepository = orderRepository;
        this.notificationService = notificationService;
        this.logger = logger;
        this.discountPolicy = discountPolicy;
    }

    public void checkout(String email, double amount) {

        orderRepository.saveOrder();
        double finalAmount = discountPolicy.calculateDiscount(amount);
        paymentService.processPayment(finalAmount);
        notificationService.sendEmail(email);
        logger.logTransaction();
    }
}

public class Starter {
    public static void main(String[] args) {

        // 1. Payment method
        PaymentMethod paymentMethod = new CreditCardPayment();

        // 2. Payment service
        PaymentService paymentService = new DefaultPaymentService(paymentMethod);

        // 3. Digər services
        OrderRepository repository = new DatabaseOrderRepository();

        NotificationService notification = new EmailService();

        Logger logger = new LoggerService();

        DiscountPolicy discount = new DiscountService();

        // 4. OrderService obyektinin yaradılması
        OrderService order = new OrderService(
                paymentService,
                repository,
                notification,
                logger,
                discount
        );

        // 5. Sifarişin tamamlanması
        order.checkout("shems.mahmudlu@gmail.com", 1500);
    }
}

