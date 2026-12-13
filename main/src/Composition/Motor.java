public class Motor {
    String name;
    String col;
    Engine engine;

    Motor(String a, String b, String engineType){
        this.name = a;
        this.col = b;
        this.engine = new Engine(engineType);
    }

    void start(){
        engine.start();
        System.out.println(this.col + " " + this.name + " is running.\nThanks to the " + this.engine.type + " engine.");
    }

}
