package Colletions;

import java.util.*;

class Patient {
    int patientId;
    String patientName;
    int age;
    String contact;
    int emergencyLevel;

    Patient(int patientId, String patientName, int age,
            String contact, int emergencyLevel) {

        this.patientId = patientId;
        this.patientName = patientName;
        this.age = age;
        this.contact = contact;
        this.emergencyLevel = emergencyLevel;
    }

    public String toString() {
        return "ID: " + patientId +
               ", Name: " + patientName +
               ", Age: " + age +
               ", Contact: " + contact +
               ", Emergency Level: " + emergencyLevel;
    }
}

public class Hospitalpatientmanagement {

    public static void main(String[] args) {

        ArrayList<Patient> patients = new ArrayList<>();

        Patient p1 = new Patient(103, "Arun", 25, "9876543210", 2);
        Patient p2 = new Patient(101, "Kumar", 45, "9876543211", 1);
        Patient p3 = new Patient(105, "Priya", 30, "9876543212", 3);
        Patient p4 = new Patient(102, "Ravi", 50, "9876543213", 1);

        patients.add(p1);
        patients.add(p2);
        patients.add(p3);
        patients.add(p4);

        System.out.println("1. ALL PATIENTS");

        for (Patient p : patients) {
            System.out.println(p);
        }


        Deque<Patient> waitingList = new ArrayDeque<>();

        waitingList.addLast(p1);
        waitingList.addLast(p2);
        waitingList.addLast(p3);

        waitingList.addFirst(p4);

        System.out.println("\n2. WAITING LIST");

        for (Patient p : waitingList) {
            System.out.println(p);
        }

        waitingList.removeFirst();
        waitingList.removeLast();


        HashMap<Integer, Patient> patientMap = new HashMap<>();

        for (Patient p : patients) {
            patientMap.put(p.patientId, p);
        }

        System.out.println("\n3. SEARCH PATIENT");

        System.out.println(patientMap.get(101));


        PriorityQueue<Patient> emergencyQueue =
                new PriorityQueue<>(
                    Comparator.comparingInt(p -> p.emergencyLevel)
                );

        emergencyQueue.add(p1);
        emergencyQueue.add(p2);
        emergencyQueue.add(p3);
        emergencyQueue.add(p4);

        System.out.println("\n4. EMERGENCY PRIORITY");

        while (!emergencyQueue.isEmpty()) {
            System.out.println(emergencyQueue.poll());
        }


        HashSet<String> contacts = new HashSet<>();

        for (Patient p : patients) {
            contacts.add(p.contact);
        }

        contacts.add("9876543210");

        System.out.println("\n5. UNIQUE CONTACT NUMBERS");

        for (String contact : contacts) {
            System.out.println(contact);
        }


        Stack<Patient> visitedPatients = new Stack<>();

        visitedPatients.push(p1);
        visitedPatients.push(p2);
        visitedPatients.push(p3);

        System.out.println("\n6. RECENTLY VISITED PATIENT");

        System.out.println(visitedPatients.peek());

        visitedPatients.pop();


        TreeSet<Integer> sortedIds = new TreeSet<>();

        for (Patient p : patients) {
            sortedIds.add(p.patientId);
        }

        System.out.println("\n7. SORTED PATIENT IDs");

        System.out.println(sortedIds);


        TreeMap<Integer, Patient> sortedPatients = new TreeMap<>();

        for (Patient p : patients) {
            sortedPatients.put(p.patientId, p);
        }

        System.out.println("\n8. PATIENTS SORTED BY ID");

        for (Map.Entry<Integer, Patient> entry :
                sortedPatients.entrySet()) {

            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }
    
}
