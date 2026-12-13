public class Dog extends Animal{
    String move;
    double radius;

    Dog(String a, String b, double r){
        super(a);
        this.move = b;
        this.radius = r;
    }

    @Override
    String move(){
        return "This " + this.name + " is moving.";
    }

    double area(){
        return Math.PI * Math.pow(radius, 2);
    }
}
