import java.util.concurrent.TimeUnit;

public class Assistant extends Thread {

    public Assistant(String name) {
        super(name);
    }

    @Override
    public void run() {
        try {
            while (true) {
                if (!Clinic.isOpen.get() && Clinic.entrance.isEmpty()) {
                    break;
                }

                Patient patient = Clinic.entrance.poll(200, TimeUnit.MILLISECONDS);

                if (patient == null) {
                    if (!Clinic.USE_EXTENDED && Clinic.entrance.isEmpty() && Clinic.assistantsBusy.get() == 0) {
                        Clinic.closeClinic();
                    }
                    continue;
                }

                Clinic.assistantsBusy.incrementAndGet();
                try {
                    if (!Clinic.tryReserveRegistrationSlot()) {
                        Clinic.closeClinic();
                        break;
                    }

                    patient.ticket = new Ticket();
                    System.out.println("Register patient with ticket number: " + patient.ticket.number);
                    Clinic.registerPatient(patient);

                    TimeUnit.SECONDS.sleep(1);

                    if (Clinic.USE_EXTENDED &&
                        Clinic.registeredPatients.get() >= Clinic.MAX_PATIENTS_TO_TREAT) {
                        Clinic.closeClinic();
                        break;
                    }
                } finally {
                    Clinic.assistantsBusy.decrementAndGet();
                }

                if (!Clinic.USE_EXTENDED && Clinic.entrance.isEmpty() && Clinic.assistantsBusy.get() == 0) {
                    Clinic.closeClinic();
                }
            }
        } catch (InterruptedException e) {
            interrupt();
        }
    }
}