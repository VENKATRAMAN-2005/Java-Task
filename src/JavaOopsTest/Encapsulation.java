package JavaOopsTest;

public class Encapsulation {
	private int id;
    private String name;
    
	public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public static void main(String[] args) {
        Encapsulation s = new Encapsulation();

        s.setId(101);
        s.setName("Mohan");

        System.out.println(s.getId());
        System.out.println(s.getName());
    }
}
