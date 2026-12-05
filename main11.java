class Student {
    private int age;

    // Setter method
    public void setAge(int a) {
        age = a;
    }

    // Getter method
    public int getAge() {
        return age;
    }
}

public class main11 {
    public static void main(String[] args) {
        Student s = new Student();

        s.setAge(20);

        System.out.println(s.getAge());
    }
}