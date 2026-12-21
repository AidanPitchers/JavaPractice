package Super;

public class Main {
    public static void main() {
        Person person = new Person("Aidan", "Pitchers");
        person.showName();
        Student student = new Student("Aidan", "Pitchers", 78, "ID101");
        student.showName();
    }
}
