//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //Cat myCat = new Cat();

        //lambda allow converting method implementations into objects
        //lambdas can only be used in case of functional interfaces
        Printable lambdaPrintable = (p, s) -> {
            System.out.println(p + "Meow" + s);
            return "Meow";
        };
        printThing(lambdaPrintable); //we are passing the implementation directly


    }

    static void printThing(Printable thing){
        thing.print("Hello", "!");
    }
}