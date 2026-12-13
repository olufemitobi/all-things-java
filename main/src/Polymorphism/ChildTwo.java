public class ChildTwo extends Parent{
    ChildTwo(String a){
        this.name = a;
    }
    @Override
    void speak(){
        System.out.println("I am the second child.");
    }

}
