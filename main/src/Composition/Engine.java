public class Engine {
    String type;

    Engine(String a){
        this.type = a;
    }

    void start(){
        System.out.println("You start the " + this.type + " engine.");
    }
}
