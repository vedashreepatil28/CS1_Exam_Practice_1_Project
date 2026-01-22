public class IceCreamShop {
    String name;
    boolean isOpen;
    int numberOfFlavors;
    int randomInt;
    String flavor;
    double randomNum;

    private IceCream numberOfScoops;


    public static void main(String[] args) {
        IceCreamShop creamery = new IceCreamShop();

    }
    public IceCreamShop(){
        System.out.println("Hello World! Good luck on you exams!");
        name = "Scoops & Loops: The Code Creamery";
        isOpen = true;
        numberOfFlavors = 32;
        System.out.println("Welcome to " + name + "! It is " + isOpen + " that we are open. We have " + numberOfFlavors + " flavors.");
        randomDiscount();
        specialOfTheDay();
        countScoops();
        printInfo();
        chefsChoice();
    }

    public void randomDiscount(){
       randomInt = (int)(Math.random()* 30);
        System.out.println("We spun the discount wheel and you get " + randomInt + " percent off your order!");

    }

    public void specialOfTheDay(){
      flavor = "rasberry";
        System.out.println("Today’s special is " + flavor + ".");

    }

    public void countScoops() {
        for (int x = 0; x < 5; x = x + 1) {
            System.out.println(x + 1);
        }
        System.out.println(" ");
        for (int x = 2; x < 12; x = x + 3) {
            System.out.println(x);
        }
        System.out.println(" ");
        for (int x = 8; x >= 0; x = x - 1) {
            System.out.print(x + ", ");

        }
    }

    public void chefsChoice(){
        double randomNum = (Math.random());
        if (randomNum<0.25){
            System.out.println("The chef recommends a Banana Split.");
        }
        if (randomNum>=0.25&& randomNum<=0.5){
            System.out.println("The chef recommends a Turtle Sundae.");
        }

        if (randomNum>0.5&& randomNum<=0.75){
            System.out.println("The chef recommends a Hot Fudge Sundae.");
        }
        if (randomNum<0.75){
            System.out.println("The chef recommends The Vermonster.");
        }

    }

    public void printInfo(){
        IceCream order = new IceCream();
        order.IceCream1(5, "strawberry", true);
    }





}
