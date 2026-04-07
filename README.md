# Medical Clinic Simulation (Java)

This project simulates the workflow of a small medical clinic using **multithreading in Java**.

Patients arrive at the clinic with different complaints, assistants register them and assign ticket numbers, and doctors treat them based on the waiting room queue.

The program demonstrates **thread coordination, synchronization, and concurrent programming concepts**.

---

# How the Simulation Works

The simulation contains the following actors:

### Patients
- Arrive at the clinic with a medical complaint.
- Wait at the entrance queue.
- After registration they move to the waiting room.
- Wait until a doctor calls their ticket number.
- Leave after treatment.

### Assistants
- Register patients at the entrance.
- Assign a unique ticket number.
- Transfer the patient to the waiting room.

### Doctors
- Select patients randomly from the waiting room.
- Announce the next patient.
- Treat the patient based on the complaint duration.

---

## Output

![output](output.png)

---

# Complaint Types

Each complaint has a different treatment time:

| Complaint | Treatment Time |
|----------|---------------|
| COLD | 1 second |
| NAUSEA | 2 seconds |
| HEADACHE | 3 seconds |
| FEVER | 4 seconds |

---

# Program Flow

1. Patients arrive at the clinic entrance.
2. Two assistants register patients.
3. Registered patients move to the waiting room.
4. Doctors start treating patients.
5. After treatment, patients go home.

---

# Basic Task

The number of patients is predefined.

- Patients start at the entrance queue.
- Assistants register them.
- Doctors treat them.
- Clinic closes when all patients are processed.

---

# Extended Task

Patients arrive continuously.

- A generator thread creates new patients every **0.2 seconds**.
- Assistants register patients until the clinic reaches its daily capacity.

Maximum patients per day:

```

MAX_PATIENTS_TO_TREAT = doctors * 10

```

---

# Technologies Used

- Java
- Multithreading
- Synchronization
- BlockingQueue
- Atomic variables
- Thread coordination

---

# How to Run

### Compile

```
javac *.java
```

### Run

```
java Clinic
```

---

# Example Output

```
Register patient with ticket number: 1
Register patient with ticket number: 2
Register patient with ticket number: 3

Doctor House - next patient: 1
Patient with number: 1 has been treated. Going home.

Doctor Grey - next patient: 2
Patient with number: 2 has been treated. Going home.
```

---

# Learning Goals

This project demonstrates:

* thread lifecycle
* thread communication
* synchronization
* concurrent queues
* producer-consumer pattern

---

# Author

Jafar Hasanli
Computer Science Student
Eötvös Loránd University
