//BRO CODE PROJECTS
//Calculate Area of Rectangle...
//import java.util.Scanner;
//class myClass {
//    public static void main(String[] args){
//        //Accepting User Input
//        Scanner input = new Scanner(System.in);
//        System.out.print("Enter your full name: ");
//        String fullName = input.nextLine();
//        System.out.println("Full Name: " + fullName);
//        //Area & Perimeter of a Rectangle
//        System.out.println("What is the length of the rectangle? ");
//        int length = input.nextInt();
//        System.out.println("What is the breadth of the rectangle? ");
//        int breadth = input.nextInt();
//        int perimeter = 2 * (length + breadth);
//        int area = length * breadth;
//        System.out.println("Given that:\nLength = " + length + "cm\nBreadth = " + breadth + "cm");
//        System.out.println("Perimeter of Rectangle = " + perimeter + "cm");
//        System.out.println("Area of Rectangle = " + area + "cm^2");
//        input.close();
//
//    }
//}


//MAD LIBS Game - insert stuff
//import java.util.Scanner;

//public class myClass {
//    public static void main(String[] args){
//        String noun1,verb1,adj1;
//        String noun2,verb2,adj2;
//        int num1,num2;
//
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.print("Enter a name: ");
//        noun1 = scanner.nextLine();
//        System.out.print("Enter a verb: ");
//        verb1 = scanner.nextLine();
//        System.out.print("Enter an adjective: ");
//        adj1 = scanner.nextLine();
//        System.out.print("Enter any number: ");
//        num1 = scanner.nextInt();
//        scanner.nextLine();
//        System.out.print("Enter a name: ");
//        noun2 = scanner.nextLine();
//        System.out.print("Enter a verb: ");
//        verb2 = scanner.nextLine();
//        System.out.print("Enter an adjective: ");
//        adj2 = scanner.nextLine();
//        System.out.print("Enter any number: ");
//        num2 = scanner.nextInt();
//
//        System.out.println("I saw " + noun1 + " " + verb1 + " at Central Park " + num1 + " days ago.");
//        System.out.println(noun2 + " approached him " + adj1 + ". He asked him why he was " + verb1 + "ing " + adj2 + ".");
//        System.out.println("\"Tbh, idgaf. Carry on weird ahh nigga. I came her to " + verb2 + " " + num2 + " mins ago.\"");
//        scanner.close();
//    }
//}


//Printf, Math & generating random numbers
//import java.util.Random;
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        System.out.println("Generating Random Numbers");
//        Random random = new Random();
//        Scanner scanner = new Scanner(System.in);
//        int num1 = random.nextInt(1,11);
//        int num2 = random.nextInt(1,101);
//        int num3 = random.nextInt(1,1001);
//        System.out.printf("Random Number: %d\n",num1);
//        System.out.printf("Random Number: %d\n",num2);
//        System.out.printf("Random Number: %d\n",num3);
//
//        System.out.print("Input value of radius: ");
//        double r = scanner.nextDouble();
//        System.out.printf("Given that, radius = %.2f\n",r);
//        double circumference = 2 * Math.PI * r;
//        double area = Math.PI * Math.pow(r, 2);
//        double volume = ((double) 4 /3) * Math.PI * Math.pow(r, 3);
//        System.out.printf("Circumference: %.2fcm\n",circumference);
//        System.out.printf("Area:          %.2fcm²\n",area);
//        System.out.printf("Volume:        %.2fcm³\n",volume);
//        scanner.close();
//    }
//}


//Compound Interest Calculator
//import java.util.Scanner;
//
//public class myClass {
//    public static void main(String[] args){
//        Scanner scanner = new Scanner(System.in);
//
//        System.out.println("Remember that A = P(1 + R)^T");
//        System.out.print("Enter the value of P: ");
//        double P = scanner.nextDouble();
//        System.out.print("Enter the value of R: ");
//        double R = (scanner.nextDouble())/100;
//        System.out.print("Enter the value of T: ");
//        int    T = scanner.nextInt();
//
//        double A = P * Math.pow((1 + R), T);
//
//        System.out.printf("Amount = #%,.2f",A);
//        scanner.close();
//    }
//}


//import java.util.Scanner;
//String Functions
//public class myClass {
//    public static void main(String[] args){
//        System.out.println("INTRO TO STRING FUNCTIONS");
//        String test = "This is a String";
//        String sub1 = test.substring(10, 16);
//        System.out.println(sub1);
//        System.out.print("Enter email: ");
//        Scanner scanner = new Scanner(System.in);
//        String email = scanner.nextLine();
//        if(email.contains(" ")){
//            System.out.println("Emails can't contain spaces.");
//        } else if (email.contains("_")) {
//            System.out.println("Emails can't contain underscores.");
//        } else if (!email.contains("@")) {
//            System.out.println("Emails must have '@' symbol.");
//        } else {
//            String username = email.substring(0, (email.indexOf("@")));
//            String domain = email.substring(email.indexOf("@")+1);
//            System.out.println("Hello, " + username);
//            System.out.println("Username: " + username.toUpperCase());
//            System.out.println("Domain :  " + domain);
//        }
//    }
//}


//Weight and Temperature Conversion
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        char choice;
//        double value = 0.00;
//
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter value: ");
//        value = scanner.nextDouble();
//
//        System.out.println("Convert to ? \nA = kg to lbs \nB = lbs to kg \nC = °F to °C \nD = °C to °F");
//        choice = scanner.next().toUpperCase().charAt(0);
//
//        if(choice == 'A'){
//            value *= 2.2046;
//            System.out.println(value + "lbs");
//        } else if (choice == 'B'){
//            value *= 0.45359;
//            System.out.println(value + "kg");
//        } else if (choice == 'C'){
//            value = 5 * (value - 32)/9;
//            System.out.println(value + "°C");
//        } else if (choice == 'D') {
//            value = (9 * value/5) + 32;
//            System.out.println(value + "°F");
//        }
//        else{
//                System.out.println("Invalid choice.");
//            }
//        }
//    }


//ENHANCED SWITCHES
//import org.w3c.dom.ls.LSOutput;
//
//import javax.crypto.spec.PSource;
//import  java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        //Weekday or Weekend
//        String choice;
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter a day of the week: ");
//        choice = scanner.nextLine();
//        switch(choice.toLowerCase()){
//            case "monday","tuesday","wednesday","thursday","friday" -> System.out.println("It is a weekday");
//            case "sunday","saturday" -> System.out.println("It is the weekend");
//            default -> System.out.println("A day of the week, DUMBASS");
//        }
//    }
//}



//NUMBER GUESSING GAME WITH COUNTDOWN
//import java.util.Scanner;
//import java.util.Random;
//
//public class myClass {
//    public static void main(String[] args) throws InterruptedException {
//        System.out.println("NUMBER GUESSING GAME");
//        int num1 = 0;
//        int num2 = 0;
//        int i = 1;
//        char choice = 'Y';
//        Random random = new Random();
//        Scanner scanner = new Scanner(System.in);
//        while(choice == 'Y'){
//            i = 1;
//            num1 = random.nextInt(1,51);
//            System.out.print("Enter a number between 1-50: ");
//            num2 = scanner.nextInt();
//            while(num2 != num1){
//                String x = (num2 > num1) ? "Lower" : "Higher";
//                System.out.println(x);
//                System.out.print("Try again: ");
//                num2 = scanner.nextInt();
//                i++;
//            }
//            if(num2 == num1){
//                Thread.sleep(1000);
//                System.out.println("Congratulations! You guessed correctly after " + i + " tries!");
//                System.out.println("Do you want to continue(Y/N): ");
//                choice = scanner.next().toUpperCase().charAt(0);
//            }
//        }
//        scanner.close();
//    }
//}


//CALCULATOR
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        double num1 = 0;
//        double num2 = 0;
//        double result = 0;
//        char sign;
//        Scanner scanner = new Scanner(System.in);
//        System.out.print("Enter first number: ");
//        num1 = scanner.nextInt();
//        System.out.print("Enter second number: ");
//        num2 = scanner.nextInt();
//        System.out.print("Enter sign: ");
//        sign = scanner.next().charAt(0);
//
//        switch(sign){
//            case '+' -> result = num1 + num2;
//            case '-' -> result = num1 - num2;
//            case '/' -> {
//                if(num2 > 0){
//                    result = num1 / num2;
//                } else {
//                    System.out.println("You can't divide any number by 0");
//                }
//            }
//            case '*' -> result = num1 * num2;
//            case '^' -> result = Math.pow(num1,num2);
//        }
//        System.out.println("Result is: " + result);
//        scanner.close();
//    }
//}



//LUDO GAME
//import java.util.Scanner;
//import java.util.Random;
//public class myClass {
//    public static void main(String[] args){
//        int num = 0;
//        Scanner scanner = new Scanner(System.in);
//        Random random = new Random();
//        System.out.println("The Ludo Game");
//        System.out.print("How many dice do you want to roll? ");
//        int x = scanner.nextInt();
//
//        for(int i = 0; i < x; i++){
//            int j = random.nextInt(1,7);
//            System.out.println("You rolled: " + j);
//            rollDie(j);
//            num += j;
//        }
//        System.out.println("Total = " + num);
//    }
//    static void rollDie(int num){
//        switch (num){
//            case 1 -> System.out.println(
//                    " ----- " +"\n"+
//                    "|     |" +"\n"+
//                    "|  ●  |" +"\n"+
//                    "|     |" +"\n"+
//                    " ----- ");
//            case 2 -> System.out.println(
//                    " ----- " +"\n"+
//                    "|●    |" +"\n"+
//                    "|     |" +"\n"+
//                    "|    ●|" +"\n"+
//                    " ----- ");
//            case 3 -> System.out.println(
//                    " ----- " +"\n"+
//                    "|●    |" +"\n"+
//                    "|  ●  |" +"\n"+
//                    "|    ●|" +"\n"+
//                    " ----- ");
//            case 4 -> System.out.println(
//                    " ----- " +"\n"+
//                    "|●   ●|" +"\n"+
//                    "|     |" +"\n"+
//                    "|●   ●|" +"\n"+
//                    " ----- ");
//            case 5 -> System.out.println(
//                    " ----- " +"\n"+
//                    "|●   ●|" +"\n"+
//                    "|  ●  |" +"\n"+
//                    "|●   ●|" +"\n"+
//                    " ----- ");
//            case 6 -> System.out.println(
//                    " ----- " +"\n"+
//                    "|●   ●|" +"\n"+
//                    "|●   ●|" +"\n"+
//                    "|●   ●|" +"\n"+
//                    " ----- ");
//        }
//    }
//}


//ARRAYS
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        int x = 0;
//        String item;
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("What kind of items are in the array \n(Note: input must be singular)? ");
//        item = scanner.next();
//        String[] string;
//        System.out.printf("How many %ss are in your array? ",item);
//        x = scanner.nextInt();
//        scanner.nextLine();
//        string = new String[x];
//
//        for(int i = 0; i < string.length; i++){
//            System.out.printf("Enter a %s: ",item);
//            string[i] = scanner.nextLine();
//        }
//        System.out.printf("\n%s(s): ",item);
//        for(String fruit : string){
//            System.out.print(fruit + " ");
//        }
//        scanner.close();
//    }
//}



//ROCK PAPER SCISSORS GAME
//import java.util.Scanner;
//import java.util.Random;
//public class myClass {
//    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//        Random random = new Random();
//        String name;
//        char stay = 'Y';
//        int choice = 0;
//        int playerScore= 0;
//        int compScore = 0;
//        System.out.println("Welcome to the rock paper scissors game!");
//        System.out.print("Please enter your name: ");
//        name = scanner.nextLine();
//        while(stay == 'Y'){
//            System.out.println("GUIDELINES: \nEnter 1 - Rock, 2 - Paper, 3 - Scissors\nChoose wisely!");
//            System.out.print("Make a choice[1/2/3]: ");
//            choice = scanner.nextInt();
//            if (choice == 1) {
//                System.out.println("You chose: Rock");
//            } else if (choice == 2) {
//                System.out.println("You chose: Paper");
//            } else if (choice == 3) {
//                System.out.println("You chose: Scissors");
//            } else {
//                System.out.println("Invalid");
//            }
//            int compChoice = random.nextInt(1, 4);
//            System.out.println("Computer chose: " + comp(compChoice));
//
//            if ((choice == 1 && compChoice == 3) || (choice == 2 && compChoice == 1) || (choice == 3 && compChoice == 2)) {
//                System.out.printf("Congrats, %s. You WON\n", name);
//                playerScore++;
//            } else if ((compChoice == 1 && choice == 3) || (compChoice == 2 && choice == 1) || (compChoice == 3 && choice == 2)) {
//                System.out.println("Computer Won. You LOST");
//                compScore++;
//            } else {
//                System.out.println("Tie");
//            }
//            System.out.print("Do you want to play again[Y/N]? ");
//            stay = scanner.next().toUpperCase().charAt(0);
//            if(stay == 'N'){
//                System.out.printf("Score: \n%s: %d\nComputer: %d", name, playerScore, compScore);
//            }
//        }
//    }
//    static String comp(int x){
//        if(x == 1){
//            return "Rock";
//        } else if(x == 2){
//            return "Paper";
//        } else if(x == 3) {
//            return "Scissors";
//        } else {
//            return "Invalid";
//        }
//    }
//}




//SEARCH AN ARRAY
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args) {
//        //Search for a number
//        Scanner scanner = new Scanner(System.in);
//        int[] num = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
//        System.out.print("Enter the number you're searching for: ");
//        int target1 = scanner.nextInt();
//        scanner.nextLine();
//
//        for (int i = 0; i < num.length; i++) {
//            int j = num[i];
//            if (j == target1) {
//                System.out.println("Found the target at index: " + i);
//                break;
//            }
//        }
//
//        String[] fruits = {"Apple", "Berry", "Cherry", "Orange"};
//        System.out.print("Enter the word you're searching for: ");
//        String target2 = scanner.nextLine();
//
//        for (int i = 0; i < fruits.length; i++) {
//            String j = fruits[i];
//            if (target2.equals(fruits[i])) {
//                System.out.println("Target found at index: " + i);
//            }
//        }
//    }
//}



//VARARGS - Instead of Overloading Methods
//public class myClass {
//    public static void main(String[] args){
//        System.out.println("Using Variable Arguments can help a lot.");
//        System.out.println("Instead of declaring many variables in methods, just do that.");
//        System.out.println(add(1,2,3,4,5));
//        System.out.println(avg(2,3,4));
//    }
//    static int add(int... numbers){
//        int sum = 0;
//        for(int num : numbers){
//            sum += num;
//        }
//        return sum;
//    }
//    static double avg(int... numbers){
//        double sum = 0;
//        for(double num : numbers){
//            sum += num;
//        }
//        return sum/ numbers.length;
//    }
//}



//2D ARRAYS
//public class myClass {
//    public static void main(String[] args){
//        char[] str1 = {'1','2','3'};
//        char[] str2 = {'4','5','6'};
//        char[] str3 = {'7','8','9'};
//        char[] str4 = {'*','0','#'};
//
//        char[][] strings = {str1, str2, str3, str4};
//
//        for(char[] string : strings){
//            for(char str : string){
//                System.out.print(str + " ");
//            }
//            System.out.println();
//        }
//
//    }
//}


//QUIZ GAME...
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("WELCOME TO QUIZ 101");
//        String[] questions = {  "Who developed the object-oriented language known as C++?",
//                                "Who played Bruce Wayne in 'The Batman'?",
//                                "Who killed Vecna in the fifth season of the Netflix series 'Stranger Things'?",
//                                "Did Mark Grayson have a brother in 'Invinsible'?",
//                                "Who was known as the Quincy King in 'Bleach: TYBW'?",
//                                "Why did Matthew Murdock not kill Wilson Fisk as Daredevil?",
//                                "Which character is fit to replace the Soul King after his demise?"};
//
//        String[] options = {    "\nA. Bjarne S.\nB. Charles Babbage\nC. Malcolm Todd\nD. Tom Cruise",
//                                "\nA. Tom Holland\nB. Robert Pattinson\nC. George Bruce\nD. Dick Sandler",
//                                "\nA. Eleven\nB. Will\nC. Will's Mom\nD. Henry",
//                                "\nA. Yes, he did\nB. No, he didn't\nC. I don't know\nD. I'll rather not say",
//                                "\nA. Byakuya Kuchiki\nB. Uryu Ishida\nC. Orihime Inoue\nD. Ywhach",
//                                "\nA. Bull's Eye didn't want him to\nB. Foggy Nelson was his son\nC. For justice to prevail\nD. The Hand protected him",
//                                "\nA. Toshiro Hitsugaya\nB. Ichigo Kurosaki\nC. Rukia Kuchiki\nD. Retsu Unohana"};
//
//        char[] answers = {'A','B','C','A','D','C','B'};
//        char input;
//        int score = 0;
//        for(int i = 0; i < questions.length; i++){
//            System.out.print(i+1 + ". " + questions[i]);
//            System.out.println(options[i]);
//            System.out.print("Enter your answer: ");
//            input = scanner.next().toUpperCase().charAt(0);
//            if(input == answers[i]){
//                System.out.println("CORRECT!");
//                score++;
//            } else {
//                System.out.println("INCORRECT!");
//            }
//        }
//        System.out.println("SCORE: " + score + "/" + questions.length);
//    }
//}



//Object-oriented Programming
//A file named Animal.java which inherits characteristics and methods Organism.java
//public class Animal extends Organism {
//    String name = "Spongebob";
//    int age;
//    double gpa;
//    String email;
//    static int numOfAnimals = 0;
//
//    Animal() {
//        this.name = "Guest";
//        this.age = 0;
//        this.gpa = 0;
//        this.email = "Not provided";
//        numOfAnimals++;
//    }
//
//    Animal(String a) {
//        this.name = a;
//        this.age = 0;
//        this.gpa = 0;
//        this.email = "Not Provided";
//        numOfAnimals++;
//    }
//
//    Animal(String a, int b) {
//        this.name = a;
//        this.age = b;
//        this.gpa = 0;
//        this.email = "Not Provided";
//        numOfAnimals++;
//    }
//
//    Animal(String a, int b, double c) {
//        this.name = a;
//        this.age = b;
//        this.gpa = c;
//        this.email = "Not Provided";
//        numOfAnimals++;
//    }
//    Animal(String a, int b, double c, String d) {
//        this.name = a;
//        this.age = b;
//        this.gpa = c;
//        this.email = d;
//        numOfAnimals++;
//    }
//
//    void drive() {
//        System.out.println(this.name + " drives the Red Mustang");
//    }
//}



//Inheritance, super(), @Override and toString() method - Main class
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        System.out.println("Imma just show you a 'lil bit of Inheritance, super(), @Override and toString() method. Chill.");
//        Scanner scanner = new Scanner(System.in);
//
//        Parent parent1 = new Parent("Charlie Cox", 42);
//        Child child1 = new Child("Matthew Murdock", 38, 4.00);
//
//        parent1.showDetails();
//        child1.showDetails();
//        System.out.println(parent1);
//    }
//}

//File - Parent.java
// public class Parent {
//    String name;
//    int age;
//
//    Parent(String a, int b){
//        this.name = a;
//        this.age = b;
//    }
//    void showDetails(){
//        System.out.println(this.name + " is just " + this.age + " years. Let him be.");
//    }
//    public String toString(){
//       return this.name + " is " + this.age + " years.";
//    }
//}

//File - Child.java
//public class Child extends Parent{
//    double gpa;
//
//    Child(String a, int b, double c){
//        super(a,b);
//        this.gpa = c;
//    }
//
//    @Override
//    void showDetails(){
//        System.out.println(this.name + " is just " + this.age + " years, and has a GPA of: " + this.gpa + ". Let him be");
//    }
//
//}



//ABSTRACTION
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        //Animal animal = new Animal(); ---Animal is abstract, cannot be instantiated.
//        Scanner scanner = new Scanner(System.in);
//        String dog, cat;
//        double r, l;
//        System.out.print("Enter any breed of Dogs: ");
//        dog = scanner.nextLine();
//
//        System.out.print("Enter any breed of Cats: ");
//        cat = scanner.nextLine();
//
//        System.out.print("Enter the radius of the circle: ");
//        r = scanner.nextDouble();
//        scanner.nextLine();
//
//        System.out.print("Enter the length of the cube: ");
//        l = scanner.nextDouble();
//        scanner.nextLine();
//
//
//        Dog dog1 = new Dog(dog, "bark", r);
//        Cat cat1 = new Cat(cat, "meow", l);
//        System.out.println(dog1.move());
//        System.out.println(cat1.move());
//
//        System.out.printf("Area of the Circle is: %.2f\n",dog1.area());
//        System.out.printf("Area of the Cube is: %.2f\n",cat1.area());
//        //animal.move("animal"); ----------whatever line 661 says.
//
//    }
//}



//INTERFACES
//public class myClass {
//    public static void main(String[] args){
//        System.out.println("INTERFACES: \n1. Can not create constructors\n2. Variables must be assigned values" +
//                "\n3. Are not Classes\n4. Multiple Interfaces can be 'implemented' in one class");
//        System.out.println("An interface is a blueprint for a class that specifies a set of abstract methods that" +
//                " implementing classes MUST define");
//        Me me = new Me();
//        You you = new You();
//        PreyPredates pp = new PreyPredates();
//        me.hunt();
//        you.flee();
//        pp.hunt();
//        pp.flee();
//    }
//}



//POLYMORPHISM & RUNTIME POLYMORPHISM
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        Scanner scanner = new Scanner(System.in);
//        System.out.println("All to know about polymorphism: " +
//                "\n1. Objects can identify as other objects\n2. Objects can be treated as objects of a common super-class");
//        System.out.println();
//
//        char choice;
//        int type;
//        Parent parent;
//
////        ChildOne child1 = new ChildOne("Abby");
////        ChildTwo child2 = new ChildTwo("Bella");
////        ChildThree child3 = new ChildThree("Charlie");
//
//        System.out.print("Would you like children[Y/N]? ");
//        choice = scanner.next().toUpperCase().charAt(0);
//
//        if(choice == 'Y'){
//            System.out.println("There are just 3, which one do you want? ");
//            System.out.print("Child 1, 2 or 3? ");
//            type = scanner.nextInt();
//            scanner.nextLine();
//            if(type == 1){
//                String name;
//                System.out.print("Input name of first child: ");
//                name = scanner.nextLine();
//                parent = new ChildOne(name);
//                parent.speak();
//            } else if (type == 2) {
//                String name;
//                System.out.print("Input name of second child: ");
//                name = scanner.nextLine();
//                parent = new ChildTwo(name);
//                parent.speak();
//            } else if (type == 3){
//                String name;
//                System.out.print("Input name of third child: ");
//                name = scanner.nextLine();
//                parent = new ChildOne(name);
//                parent.speak();
//            }
//        }
////        ChildOne[] children = {child1, child2, child3}; ---This wouldn't work because of the super class isn't the object.
////        Parent[] children = {child1, child2, child3}; //The Appropriate Super Class.
////        for(Parent child : children){
////            System.out.println(child.name);
////        }
//    }
//}



//GETTER AND SETTER METHODS
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        Scanner input = new Scanner(System.in);
//        char choice;
//        System.out.println("You can't access or re-assign private variables of another class.");
//        Car car = new Car("Bentley", "Black", 50000);

////        System.out.println(car.col); ----These won't work
////        System.out.println(car.col);
////        System.out.println(car.price);
//
//        car.info();
//        System.out.print("\nDo you want to change properties of car? ");
//        choice = input.next().toUpperCase().charAt(0);
//
//        if(choice == 'Y'){
//            System.out.print("Enter color of choice: ");
//            car.setColor(input.next());
//            System.out.print("Enter price on tag: ");
//            car.setPrice(input.nextInt());
//            input.nextLine();
//
//            car.info();
//        } else if (choice == 'N') {
//            System.out.println("Have a good day, Sir/Ma");
//        } else {
//            System.out.println("Enter 'Y' or 'N' ");
//        }
//    }
//}




//AGGREGATION
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        String name1, name2, name3;
//        int pages1, pages2, pages3;
//        Scanner scanner = new Scanner(System.in);
//        Book book1 = new Book("Alice in Borderland", 2101);
//        Book book2 = new Book("Twisted Hate", 355);
//        Book book3 = new Book("The Long Game", 120);
//
//        System.out.println("Enter the names and total number of pages of the three books in your possession: ");
//        System.out.print("Book 1: ");
//        name1 = scanner.nextLine();
//        System.out.print("Number of pages: ");
//        pages1 = scanner.nextInt();
//        scanner.nextLine();
//        book1 = new Book(name1, pages1);
//
//        System.out.print("Book 2: ");
//        name2 = scanner.nextLine();
//        System.out.print("Number of pages: ");
//        pages2 = scanner.nextInt();
//        scanner.nextLine();
//        book2 = new Book(name2, pages2);
//
//        System.out.print("Book 3: ");
//        name3 = scanner.nextLine();
//        System.out.print("Number of pages: ");
//        pages3 = scanner.nextInt();
//        scanner.nextLine();
//        book3 = new Book(name3, pages3);
//
//        Book[] books = {book1, book2, book3};
//        Library tobiLib = new Library("Tobi's Library", 1960, books);
//
//        tobiLib.displayInfo();
//    }
//}




//COMPOSITION
//public class myClass {
//    public static void main(String[] args){
//        Motor motor = new Motor("Ferrari", "Black", "V8");
//        motor.start();
//    }
//}



//WRAPPER CLASSES AND ARRAY LISTS
//import java.util.ArrayList;
//import java.util.Collections;
//import java.util.Scanner;
//public class myClass {
//    public static void main(String[] args){
//        Scanner scanner = new Scanner(System.in);
//        //Autoboxing
//        Integer num1 = 123;
//        Double num2 = 3.192;
//        Character sign = '$';
//        Boolean yes = true;
//
//        //Unboxing --just do same for all...
////        int x = num1;
////        System.out.println(x);
//
//        String x = Integer.toString(123);
//        String y = Double.toString(4.95);
//        String z = Character.toString('#');
//        String yeah = Boolean.toString(true);
//
//        String concat = x + y+ z + yeah;
//        System.out.println(concat);
//
//        int a = Integer.parseInt(x);
//        double b = Double.parseDouble(y);
//        char c = z.charAt(0);
//        boolean d = Boolean.parseBoolean(yeah);
//
//        System.out.println(a);
//        System.out.println(b);
//        System.out.println(c);
//        System.out.println(d);
//
//        //ARRAY LISTS
//        ArrayList<String> foods = new ArrayList<>();
//        int num;
//        System.out.print("How many food are in yor list? ");
//        num = scanner.nextInt();
//        scanner.nextLine();
//
//        for(int i = 0; i < num; i++){
//            System.out.print("Enter food #" + (i + 1) + ": ");
//            foods.add(scanner.nextLine());
//        }
//        System.out.println(foods);
//    }
//}




//Exception Handling
//import java.util.InputMismatchException;
//import java.util.Scanner;
//public  class myClass {
//    public static void main(String[] args){
//        int num1,num2;
//        Scanner scanner = new Scanner(System.in);
//        try{
//            System.out.println("Enter the numbers to be divided");
//            System.out.print("First number: ");
//            num1 = scanner.nextInt();
//            System.out.print("Second Number: ");
//            num2 = scanner.nextInt();
//            System.out.println(num1/num2);
//        } catch(ArithmeticException error){
//            System.out.println("YOU CAN'T DIVIDE ANY NUMBER BY ZERO!");
//        } catch(InputMismatchException error){
//            System.out.println("YOU CAN'T INPUT A STRING, ONLY NUMBERS");
//        } finally {
//            System.out.println("The End");
//        }
//        scanner.close();
//    }
//}



//WRITING AND READING FILES
//import java.io.*;
//public class myClass {
//    public static void main(String[] args) throws IOException {
//            String filePath1 = "C:\\Users\\joshu\\Desktop\\file.txt";
//            String textContent = """
//                    This is a new file.
//                    Created by Java.io.fileWriter.
//                    My name is John Logan.
//                    """;
//            try {
//            FileWriter write = new FileWriter(filePath1);
//            write.write(textContent);
//            write.close();
//            System.out.println("Your file has been written\n");
//            } catch (FileNotFoundException e){
//                System.out.println("File Not Found!");
//            } catch (Exception e){
//                System.out.println("Something went wrong!");
//            }
//
//        String filePath2 = "C:\\Users\\joshu\\Desktop\\file.txt";
//        BufferedReader read = new BufferedReader(new FileReader(filePath2));
//        try {
//
//            String line;
//            while ((line = read.readLine()) != null) {
//                System.out.println(line);
//            }
//            System.out.println("File has been READ.");
//        } catch (FileNotFoundException e){
//            System.out.println("File Not Found!");
//        } catch (Exception e){
//            System.out.println("Something went wrong!");
//        }
//    }
//}



////DATA STRUCTURES AND ANALYSIS
//import java.util.*;
//import java.util.Random;
//public class myClass {
//    public static void main(String[] args){
//        Scanner scanner = new Scanner(System.in);
//        Random random = new Random();
//        //STACK - this is a LIFO (Last-In-First-Out) data structure.
//        try {
//            Stack<Integer> stack = new Stack<>();
//            //use push() to add elements to the stack...
//        stack.push(random.nextInt(0, 10));
//        stack.push(random.nextInt(0, 10));
//        stack.push(random.nextInt(0, 10));
//        stack.push(random.nextInt(0, 10));
//        stack.push(random.nextInt(0, 10));
//
//            //use isEmpty() to check if your data structure is empty.
//            System.out.println("There is no data in the stack: " + stack.isEmpty());
//            //use pop() to remove the last-inserted element in the stack...
////            stack.pop();
//            //use size() to check the size of the stack.
//            System.out.println("Size of Stack: " + stack.size());
//            //use search("data") to search for the index of which the data being searched for is...
//                    if(stack.search(5) == -1){
//                        System.out.println("Not Found");
//            } else {
//                System.out.println("Found at index: " + stack.search(5));
//            }
//            //use peek() to see the last-inserted element in the stack...
//            System.out.println("The last object at the apex of the stack: " + stack.peek());
//            System.out.println(stack);
//        } catch (EmptyStackException e) {
//            System.out.println("There is no data in the stack, as earlier stated.");
//        } finally {
//            System.out.println("The End\n");
//        }
//        //QUEUE - This is a FIFO (First-in-First-out) data structure.
//        Queue<Integer> queue = new LinkedList<>();
//
//        queue.offer(random.nextInt(1, 10));
//        queue.offer(random.nextInt(1, 10));
//        queue.offer(random.nextInt(1, 10));
//        queue.offer(random.nextInt(1, 10));
//        queue.offer(random.nextInt(1, 10));
//
//        System.out.println("There is data in the queue: " + !queue.isEmpty());
//        System.out.println("Size of Queue: " + queue.size());
//        System.out.println("Searching for an inputted number from a queue of randomly-generated numbers.");
////        int num2 = scanner.nextInt();
////        scanner.nextLine();
////        int a = 0;
////        System.out.println("Queue: " + queue);
////        for(a = 0; a < queue.size(); a++){
////            System.out.println(queue);
////        }
////        System.out.println(num2 + " is found @ index: " + a);
//
////        int num1 = queue.poll();
////        System.out.println(num1);
//
//    }
//}


//Just testing array knowledge...
//public class myClass {
//    public static void main(String[] args){
//        int[][] keypad = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
//
//        for (int i = 0; i < 3; i++) {
//            for (int j = 0; j < 3; j++) {
//                System.out.println(keypad[i][j]);
//            }
//        }
//    }
//}

    //JOptionPane
//    import javax.swing.JOptionPane;
//public class myClass {
//    public static void main(String[] args) {
//        JOptionPane.showMessageDialog(null, "Enter your full name in the dialog boxes that follow.");
//        String surname = JOptionPane.showInputDialog(null, "Enter your surname: ");
//        String fname = JOptionPane.showInputDialog(null, "Enter your first name: ");
//        String lname = JOptionPane.showInputDialog(null, "Enter your last/other names: ");
//        JOptionPane.showConfirmDialog(null, "Should we proceed? ");
//        String fullName = surname + " " + fname + " " + lname;
//        JOptionPane.showMessageDialog(null, "Full Name: " + fullName);
//    }
//}

