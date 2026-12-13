public class ChildThree extends Parent{
    ChildThree(String a){
        this.name = a;
    }
    @Override
    void speak(){
        System.out.println("I am the third child.");
    }

}
