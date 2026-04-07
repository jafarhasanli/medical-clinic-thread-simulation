import java.util.concurrent.atomic.AtomicInteger;

public class Ticket {
    private static final AtomicInteger nextNumber = new AtomicInteger(1);
    public final int number;

    public Ticket() {
        this.number = nextNumber.getAndIncrement();
    }
}