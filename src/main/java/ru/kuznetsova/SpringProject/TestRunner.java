package ru.kuznetsova.SpringProject;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import ru.kuznetsova.SpringProject.config.*;
import ru.kuznetsova.SpringProject.model.Product;
import ru.kuznetsova.SpringProject.payment.*;
import ru.kuznetsova.SpringProject.repository.*;
import ru.kuznetsova.SpringProject.service.*;
import ru.kuznetsova.SpringProject.task15.*;
import ru.kuznetsova.SpringProject.task16.*;

import java.util.List;
@SpringBootApplication
@ComponentScan(basePackages = "ru.kuznetsova.SpringProject")

public class TestRunner implements CommandLineRunner {

    @Autowired
    private org.springframework.context.ApplicationContext context;

    // --- service package ---
    private final HelloService helloService;
    private final GreetingService greetingService;
    private final UserService userService;
    private final ProductService productService;
    private final OrderService orderService;
    private final NotificationServiceConsumer notificationConsumer;
    private final PrototypeService prototypeService;
    private final SingletonService singletonService;
    private final LifeCycleBean lifeCycleBean;
    private final MyService myService; // service package
    private final CalculationService calculationService;
    private final ConfigService configService;
    private final AService aService;
    private final BService bService;
    private final EmailService emailService;
    private final SmsService smsService;

    // --- repository package ---
    private final OrderRepository orderRepository;
    private final ProductRepository productRepository;
    private final UserRepository userRepository;

    // --- payment package ---
    private final PaymentServiceConsumer paymentServiceConsumer;
    private final CreditCardPaymentService creditCardPaymentService;
    private final PaypalPaymentService paypalPaymentService;

    // --- task15 ---
    private final NotificationServiceTask15 notificationServiceTask15;
    private final ServiceConfiguration serviceConfiguration;

    // --- task16 ---
    private final MyServiceTask16 myServiceTask16;
    private final CustomFactoryBean customFactoryBean;

    // --- shopping ---
    private final ShoppingCart shoppingCart;


    public TestRunner(HelloService helloService,
                      GreetingService greetingService,
                      UserService userService,
                      ProductService productService,
                      OrderService orderService,
                      NotificationServiceConsumer notificationConsumer,
                      PrototypeService prototypeService,
                      SingletonService singletonService,
                      LifeCycleBean lifeCycleBean,
                      MyService myService,
                      CalculationService calculationService,
                      ConfigService configService,
                      AService aService,
                      BService bService,
                      EmailService emailService,
                      SmsService smsService,
                      OrderRepository orderRepository,
                      ProductRepository productRepository,
                      UserRepository userRepository,
                      PaymentServiceConsumer paymentServiceConsumer,
                      CreditCardPaymentService creditCardPaymentService,
                      PaypalPaymentService paypalPaymentService,
                      NotificationServiceTask15 notificationServiceTask15,
                      ServiceConfiguration serviceConfiguration,
                      MyServiceTask16 myServiceTask16,
                      CustomFactoryBean customFactoryBean,
                      ShoppingCart shoppingCart) {

        this.helloService = helloService;
        this.greetingService = greetingService;
        this.userService = userService;
        this.productService = productService;
        this.orderService = orderService;
        this.notificationConsumer = notificationConsumer;
        this.prototypeService = prototypeService;
        this.singletonService = singletonService;
        this.lifeCycleBean = lifeCycleBean;
        this.myService = myService;
        this.calculationService = calculationService;
        this.configService = configService;
        this.aService = aService;
        this.bService = bService;
        this.emailService = emailService;
        this.smsService = smsService;
        this.orderRepository = orderRepository;
        this.productRepository = productRepository;
        this.userRepository = userRepository;
        this.paymentServiceConsumer = paymentServiceConsumer;
        this.creditCardPaymentService = creditCardPaymentService;
        this.paypalPaymentService = paypalPaymentService;
        this.notificationServiceTask15 = notificationServiceTask15;
        this.serviceConfiguration = serviceConfiguration;
        this.myServiceTask16 = myServiceTask16;
        this.customFactoryBean = customFactoryBean;
        this.shoppingCart = shoppingCart;
    }

    public static void main(String[] args) {
        SpringApplication.run(TestRunner.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

        System.out.println("--- Тестируем HelloService ---");
        System.out.println(helloService.sayHello());

        System.out.println("--- Тестируем GreetingService ---");
        greetingService.greet();

        System.out.println("--- Тестируем UserService ---");
        userService.registerUser("Anna");

        System.out.println("--- Тестируем ProductService ---");
        productService.saveProduct("Laptop");

        System.out.println("--- Тестируем OrderService ---");
        orderService.placeOrder("Order123");

        System.out.println("--- Тестируем NotificationServiceConsumer (task7) ---");
        notificationConsumer.notify("Hello via Email!");

        System.out.println("--- Тестируем области видимости (singleton vs prototype) ---");
        // Singleton: должен быть один и тот же объект
        SingletonService singleton1 = context.getBean(SingletonService.class);
        SingletonService singleton2 = context.getBean(SingletonService.class);
        System.out.println("Singleton одинаковый объект? " + (singleton1 == singleton2));
        // Prototype: должен быть новый объект при каждом запросе
        PrototypeService prototype1 = context.getBean(PrototypeService.class);
        PrototypeService prototype2 = context.getBean(PrototypeService.class);
        System.out.println("Prototype одинаковый объект? " + (prototype1 == prototype2));

        System.out.println("--- Тестируем LifeCycleService ---");
        lifeCycleBean.init();
        lifeCycleBean.cleanup();

        System.out.println("--- Тестируем MyService (service package) ---");
        myServiceTask16.performAction();

        System.out.println("--- Тестируем PaymentServiceConsumer ---");
        paymentServiceConsumer.process();

        System.out.println("--- Тестируем NotificationService (task15) ---");
        notificationServiceTask15.configure(serviceConfiguration);

        System.out.println("--- Тестируем MyServiceTask16 через CustomFactoryBean ---");
        MyServiceTask16 serviceFromFactory = customFactoryBean.getObject();
        serviceFromFactory.performAction();

        System.out.println("--- Тестируем ShoppingService ---");
        shoppingCart.showCart();
    }
}
