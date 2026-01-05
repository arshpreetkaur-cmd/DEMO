@FunctionalInterface
public interface Printable {

    //abstract method: when the method has no implementation
    //functional interface: interface having only 1 abstract method
    String print(String prefix, String suffix);

}
