public class Cat extends Animal{
    String move;
    double length;

    Cat(String a, String b, double l){
        super(a);
        this.move = b;
        this.length = l;
    }

    @Override
    String move(){
        return "This " + this.name + " is moving.";
    }

    double area(){
        return Math.pow(length, 2);
    }
}
