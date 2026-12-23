package Thread_Task;

class Examroom {
	    boolean resultPublished = false;
	    int waitingStudents = 0;

	    synchronized void waitForResult(String studentName) {
	        try {
	            waitingStudents++;
	            System.out.println(studentName + " is waiting for results.");

	            notifyAll();
	            while (!resultPublished) {
	                wait();
	            }
	            System.out.println(studentName + " received the result: PASS");
	        } catch (InterruptedException e) {
	            System.out.println(e);
	        }
	    }
	    synchronized void publishResult() {
	        try {
	            while (waitingStudents < 3) {
	                wait();
	            }
	            System.out.println("\nTeacher: Exam results published!");
	            resultPublished = true;
	            notifyAll();
	        } catch (InterruptedException e) {
	            System.out.println(e);
	        }
	    }
	}

	class Student extends Thread {
	   Examroom students;
	    String studentName;
	    Student(Examroom student, String studentName) {
	        this.students = student;
	        this.studentName = studentName;
	    }
	    public void run() {
	        students.waitForResult(studentName);
	    }
	
	}
	    public class MultipleStudents{
	    	
	    public static void main(String[] args) {
	    	Examroom student=new Examroom();
	 
	        Student s1 = new Student(student, "Student 1");
	        Student s2 = new Student(student, "Student 2");
	        Student s3 = new Student(student, "Student 3");

	        Thread teacher = new Thread(() -> {
	            student.publishResult();
	        });

	        s1.start();
	        s2.start();
	        s3.start();

	        teacher.start();
	    
	}
	}


