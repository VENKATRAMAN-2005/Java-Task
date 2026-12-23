package Colletions;
import java.util.*;

class Student {

    int rollNo;
    String name;
    int marks;
    String email;

    Student(int rollNo, String name, int marks, String email) {

        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
        this.email = email;
    }

    public String toString() {

        return "Roll No: " + rollNo +
               ", Name: " + name +
               ", Marks: " + marks +
               ", Email: " + email;
    }
}
public class StudentExaminationManagement {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<String> students=new ArrayList<>();
		
        students.add("Arun");
        students.add("Kumar");
        students.add("Priya");
        students.add("Ravi");
        
        System.out.println("1. REGISTERED STUDENTS");

        for(String name: students) {
        	System.out.println(name);
        }
        
        Student s1 = new Student(104, "Arun", 85, "arun@gmail.com");
        Student s2 = new Student(102, "Kumar", 95, "kumar@gmail.com");
        Student s3 = new Student(105, "Priya", 75, "priya@gmail.com");
        Student s4 = new Student(101, "Ravi", 90, "ravi@gmail.com");
        
        Deque<Student> registerqueue=new ArrayDeque<>();
        

       registerqueue.addLast(s1);
       registerqueue.addLast(s2);
       registerqueue.addLast(s3);

       registerqueue.addFirst(s4);

        System.out.println("\n2. REGISTRATION QUEUE");

        for (Student s :registerqueue) {
            System.out.println(s);
        }

       registerqueue.removeFirst();
       registerqueue.removeLast();
       
       HashMap<Integer,Integer> map=new HashMap<>();
       
    map.put(s1.rollNo, s1.marks);
    map.put(s2.rollNo, s2.marks);
    map.put(s3.rollNo, s3.marks);
    map.put(s4.rollNo, s4.marks);

       System.out.println("\n3. STUDENT MARKS");

       System.out.println("Roll No 102 Marks: " + map.get(102));
       
       PriorityQueue<Student> ranking=new PriorityQueue<>();
       
       ranking.add(s1);
       ranking.add(s2);
       ranking.add(s3);
       ranking.add(s4);

       System.out.println("\n4. STUDENT RANKING");

       while (!ranking.isEmpty()) {
           System.out.println(ranking.poll());
           
       }
           HashSet<String> emails=new HashSet<>();
           
           emails.add(s1.email);
           emails.add(s2.email);
           emails.add(s3.email);
           emails.add(s4.email);

           emails.add("arun@gmail.com");

           System.out.println("\n5. UNIQUE EMAIL IDS");

           for (String email : emails) {
               System.out.println(email);
           }
       
           Stack<Student> recentStudents = new Stack<>();

           recentStudents.push(s1);
           recentStudents.push(s2);
           recentStudents.push(s3);
           recentStudents.push(s4);

           System.out.println("\n6. RECENTLY ENTERED STUDENT");

           System.out.println(recentStudents.peek());

           recentStudents.pop();
           
           
           TreeSet<Integer> rollNumbers = new TreeSet<>();

           rollNumbers.add(s1.rollNo);
           rollNumbers.add(s2.rollNo);
           rollNumbers.add(s3.rollNo);
           rollNumbers.add(s4.rollNo);

           System.out.println("\n7. SORTED ROLL NUMBERS");

           System.out.println(rollNumbers);
       
           
           TreeMap<Integer, Student> sortedStudents = new TreeMap<>();

           sortedStudents.put(s1.rollNo, s1);
           sortedStudents.put(s2.rollNo, s2);
           sortedStudents.put(s3.rollNo, s3);
           sortedStudents.put(s4.rollNo, s4);

           System.out.println("\n8. STUDENT DETAILS SORTED BY ROLL NUMBER");

           for (Map.Entry<Integer, Student> entry :
                   sortedStudents.entrySet()) {

               System.out.println(entry.getKey() + " -> " + entry.getValue());
           }
           
	}

}
