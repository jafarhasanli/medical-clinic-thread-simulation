public class Patient extends Thread {
    public final Complaint complaint;
    public Ticket ticket;

    private final Object lock = new Object();
    private boolean called = false;
    private boolean treated = false;

    public Patient(Complaint complaint) {
        this.complaint = complaint;
        this.ticket = null;
    }

    @Override
    public void run() {
        try {
            synchronized (lock) {
                while (!called) {
                    lock.wait();
                }

                while (!treated) {
                    lock.wait();
                }
            }

            System.out.println("Patient with number: " + ticket.number + " has been treated. Going home.");
        } catch (InterruptedException e) {
            interrupt();
        }
    }

    public void callIn() {
        synchronized (lock) {
            called = true;
            lock.notifyAll();
        }
    }

    public void finishTreatment() {
        synchronized (lock) {
            treated = true;
            lock.notifyAll();
        }
    }
}