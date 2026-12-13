public class Car {

    private String model;
    private String col;
    private int price;

    Car(String a, String b, int c){
        this.model = a;
        this.col = b;
        this.price = c;
    }

    void info(){                //getter method
        System.out.printf("Car: %s %s\nPrice: %d",this.col,this.model,this.price);
    }

    void setColor(String a){    //setter method
        this.col = a;
    }

    void setPrice(int a){       //setter method
        this.price = a;
    }

}
