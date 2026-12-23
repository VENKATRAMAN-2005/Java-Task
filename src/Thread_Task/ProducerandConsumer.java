package Thread_Task;


	class Shared {

	    boolean available = false;

	    synchronized void produce() {
	        try {
	            for (int i = 1; i <= 3; i++) {

	                while (available) {
	                    wait();
	                }

	                System.out.println("Producer produced: " + i);
	                available = true;

	                if (i == 1)
	                    notify();
	                else
	                    notifyAll();
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    synchronized void consume(String name) {
	        try {
	            while (!available) {
	                System.out.println(name + " is waiting");
	                wait();
	            }

	            System.out.println(name + " consumed product");

	            available = false;
	            notifyAll();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}

	class Producer extends Thread {
	    Shared s;

	    Producer(Shared s) {
	        this.s = s;
	    }

	    public void run() {
	        s.produce();
	    }
	}

	class Consumer extends Thread {
	    Shared s;
	    String name;

	    Consumer(Shared s, String name) {
	        this.s = s;
	        this.name = name;
	    }

	    public void run() {
	        for (int i = 1; i <= 1; i++) {
	            s.consume(name);
	        }
	    }
	}

	public class ProducerandConsumer{
	    public static void main(String[] args) {

	        Shared s = new Shared();

	        new Consumer(s, "Consumer 1").start();
	        new Consumer(s, "Consumer 2").start();
	        new Consumer(s, "Consumer 3").start();

	        new Producer(s).start();
	    }
	}

