public class Student {

    private int id;
    private String name;
    private String department;

    public Student(int id, String name, String department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    @Override
    public String toString() {
        return id + "," + name + "," + department;
    }

    public static Student fromString(String line) {

        String[] parts = line.split(",");

        return new Student(
                Integer.parseInt(parts[0]),
                parts[1],
                parts[2]
        );
    }

    public void display() {

        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("----------------------");
    }
}