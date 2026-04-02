package greeter;

public class NormalGreeterString implements GreeterString {
    @Override
    public String greet() {
        return "Hello.";
    }
}
