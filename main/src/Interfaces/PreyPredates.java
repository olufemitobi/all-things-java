public class PreyPredates implements Predator,Prey{
    @Override
    public void hunt(){
        System.out.println("I am hunting while fleeing. Crazy world.");
    }

    @Override
    public void flee(){
        System.out.println("Avoiding predators while hunting is hard. Ngl.");
    }
}
