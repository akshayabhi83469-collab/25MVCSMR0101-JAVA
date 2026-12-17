package week3;

public class students {
    int id;
    String name;

    // 1. No-argument constructor
    public students() {
    }

    // 2. Parameterized constructor (one integer)
    public students(int id) {
        this.id = id;
    }

    // 3. Parameterized constructor (one String)
    public students(String name) {
        this.name = name;
    }

    // 4. Two-argument constructor
    public students(int id, String name) {
        this.id = id;
        this.name = name;
    }

    // Display method
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
}

class studentEX {
    public static void main(String[] args) {

        students obj = new students();
        students obj1 = new students(1, "chinnu");

        obj.display();
        obj1.display();
    }
}
