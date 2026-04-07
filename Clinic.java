import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class Clinic {
    private static final List<Patient> patients = List.of(
            new Patient(Complaint.COLD), new Patient(Complaint.FEVER), new Patient(Complaint.NAUSEA),
            new Patient(Complaint.HEADACHE), new Patient(Complaint.HEADACHE), new Patient(Complaint.COLD),
            new Patient(Complaint.FEVER), new Patient(Complaint.COLD), new Patient(Complaint.NAUSEA),
            new Patient(Complaint.COLD), new Patient(Complaint.FEVER), new Patient(Complaint.HEADACHE),
            new Patient(Complaint.NAUSEA), new Patient(Complaint.HEADACHE), new Patient(Complaint.NAUSEA)
    );

    public static final boolean USE_EXTENDED = false;

    // The entrance should have a limit of 50.
    public static final AtomicBoolean isOpen = new AtomicBoolean(true);
    public static final Doctor[] doctors = { new Doctor("House"), new Doctor("Grey"), new Doctor("Shepherd") };
    public static final int MAX_PATIENTS_TO_TREAT = doctors.length * 10;
    public static final BlockingQueue<Patient> entrance = new ArrayBlockingQueue<>(50);
    public static final List<Patient> waitingRoom = Collections.synchronizedList(new ArrayList<>());

    public static final AtomicInteger registeredPatients = new AtomicInteger(0);
    public static final AtomicInteger assistantsBusy = new AtomicInteger(0);

    public static void main(String... args) throws InterruptedException {
        if (!USE_EXTENDED) {
            entrance.addAll(patients);
        } else {
            Thread generator = new Thread(() -> {
                Complaint[] complaints = Complaint.values();
                ThreadLocalRandom rng = ThreadLocalRandom.current();

                try {
                    while (isOpen.get()) {
                        Patient p = new Patient(complaints[rng.nextInt(complaints.length)]);
                        entrance.offer(p, 100, TimeUnit.MILLISECONDS);
                        TimeUnit.MILLISECONDS.sleep(200);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            generator.setDaemon(true);
            generator.start();
        }

        Assistant assistant1 = new Assistant("Assistant-1");
        Assistant assistant2 = new Assistant("Assistant-2");

        assistant1.start();
        assistant2.start();

        TimeUnit.SECONDS.sleep(2);

        for (Doctor doctor : doctors) {
            doctor.start();
        }

        assistant1.join();
        assistant2.join();

        for (Doctor doctor : doctors) {
            doctor.join();
        }

        if (!USE_EXTENDED) {
            for (Patient patient : patients) {
                patient.join();
            }
        }

        System.out.println("Clinic closed for the day.");
    }

    // Put the patient to the waiting room
    // Let the patient start waiting for his turn
    public static void registerPatient(Patient patient) {
        if (!isOpen.get()) {
            return;
        }

        waitingRoom.add(patient);
        patient.start();
    }

    // No more patients can be registered after the clinic is closed.
    public static void closeClinic() {
        isOpen.set(false);
    }

    public static boolean tryReserveRegistrationSlot() {
        if (!isOpen.get()) {
            return false;
        }

        if (!USE_EXTENDED) {
            registeredPatients.incrementAndGet();
            return true;
        }

        while (true) {
            int current = registeredPatients.get();
            if (current >= MAX_PATIENTS_TO_TREAT) {
                return false;
            }
            if (registeredPatients.compareAndSet(current, current + 1)) {
                return true;
            }
        }
    }
}