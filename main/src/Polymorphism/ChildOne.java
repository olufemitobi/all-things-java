public class ChildOne extends Parent{
    ChildOne(String a){
        this.name = a;
    }
    @Override
    void speak(){
        System.out.println("I am the first child.");
    }
}
