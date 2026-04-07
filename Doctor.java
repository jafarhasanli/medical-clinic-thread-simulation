import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;

public class Doctor extends Thread {
    private final ThreadLocalRandom rng = ThreadLocalRandom.current();
    private final String name;

    public Doctor(String name) {
        super("Doctor-" + name);
        this.name = name;
    }

    @Override
    public void run() {
        try {
            while (Clinic.isOpen.get() || !Clinic.waitingRoom.isEmpty()) {
                Patient patient = null;

                synchronized (Clinic.waitingRoom) {
                    if (!Clinic.waitingRoom.isEmpty()) {
                        int index = rng.nextInt(Clinic.waitingRoom.size());
                        patient = Clinic.waitingRoom.remove(index);
                    }
                }

                if (patient == null) {
                    TimeUnit.MILLISECONDS.sleep(100);
                    continue;
                }

                System.out.println("Doctor " + name + " - next patient: " + patient.ticket.number);
                patient.callIn();

                TimeUnit.SECONDS.sleep(patient.complaint.getSecondsToTreatComplaint());

                patient.finishTreatment();
            }
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}