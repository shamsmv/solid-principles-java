// DIP Practice Exercise — starter code. OrderProcessor constructs its own
// MySQLDatabase, so swapping storage (or testing without a real DB) means
// editing OrderProcessor itself. See README.md in this folder for the full
// task and requirements.

import javax.xml.crypto.Data;
import java.util.ArrayList;

interface DataBase{
     void save(String order);
}

class MySQL implements DataBase{
    public void save(String order) {
        System.out.println("Saving order to MySQL: " + order);
    }
}
class MongoDB implements DataBase{
    public void save(String order) {
        System.out.println("Saving order to MongoDB: " + order);
    }
}
class FakeDatabase implements DataBase{
    private ArrayList<String> fakeDB = new ArrayList<>();
    public void save(String order) {
        fakeDB.add(order);
    }
}

class OrderProcessor {
    private final DataBase database;

    public OrderProcessor(DataBase database){
        this.database = database;
    }

    public void process(String order) {
        System.out.println("Processing order: " + order);
        database.save(order);
    }
}

public class Starter {
    public static void main(String[] args) {
        OrderProcessor byMysql = new OrderProcessor(new MySQL());
        byMysql.process("Order #1001");

        OrderProcessor byMongoDB = new OrderProcessor(new MongoDB());
        byMongoDB.process("Order 2002");

        FakeDatabase fakeDB = new FakeDatabase();
        OrderProcessor processor = new OrderProcessor(fakeDB);

        // The team wants to switch to MongoDB in production, and use an
        // in-memory fake in tests — without ever touching OrderProcessor.
    }
}
