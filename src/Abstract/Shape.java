package Abstract;

public abstract class Shape {
    abstract double area();//ABSTRACT
    // subclasses need to have this

    void display(){//Concrete- it doesnt need to be used in the subclasses
        System.out.println("This is a shape");
    }
}
