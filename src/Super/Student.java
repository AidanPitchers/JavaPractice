package Super;

public class Student extends Person {
    double ave;
    String ID;
    Student(String first, String last, double ave, String ID) {
        super(first, last);
        this.ave = ave;
        this.ID = ID;
    }
    @Override
    void showName(){
        System.out.printf("%s: %s %s with average: %.2f", this.ID, this.first, this.last, this.ave);
    }
    }

