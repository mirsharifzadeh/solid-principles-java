// DIP Practice Exercise — starter code. OrderProcessor constructs its own
// MySQLDatabase, so swapping storage (or testing without a real DB) means
// editing OrderProcessor itself. See README.md in this folder for the full
// task and requirements.

import java.util.ArrayList;
import java.util.List;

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

class OrderProcessor {

    private final OrderRepository orderRepository;

    public OrderProcessor(OrderRepository orderRepository){
        this.orderRepository = orderRepository;
    }

    public void process(String order) {
        orderRepository.save(order);
    }
}

public class Starter {
    public static void main(String[] args) {
        OrderProcessor MySQLprocessor = new OrderProcessor(new MySQLOrderRepository());
        MySQLprocessor.process("Order #1001");

        OrderProcessor mongoProcessor = new OrderProcessor(new MongoOrderRepository());
        mongoProcessor.process("Order #1010");

        InMemoryOrderRepository inMemoryOrderRepository = new InMemoryOrderRepository();

        OrderProcessor inMemoryProcessor = new OrderProcessor(inMemoryOrderRepository);
        inMemoryProcessor.process("Order #1011");
        inMemoryProcessor.process("Order #1100");

        List<String> savedOrders = inMemoryOrderRepository.getDataBase();
        System.out.println(savedOrders);

        // The team wants to switch to MongoDB in production, and use an
        // in-memory fake in tests — without ever touching OrderProcessor.

        /*
            After modifying code following DIP, now we can add new Order Repositories without touching OrderProcessor.
            I have created two more processors that work with MongoDB and In-Memory Data Base.
        */
    }
}
