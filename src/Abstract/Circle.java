package Abstract;

public class Circle extends Shape {
    double radius;
    double circumference;

    Circle(double radius){
        this.radius = radius;
        this.circumference = (2*Math.PI*this.radius); // doesnt need a this. bc only parameters need them

    }
    @Override
    double area(){
        return (Math.PI*(Math.pow(this.radius,2)));
    }
    public String toString(){
        return this.radius + " " + this.circumference;
    }
}
