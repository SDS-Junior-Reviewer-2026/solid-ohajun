package greeter;

public class GreeterFactory {
    public static GreeterString create(String formality) {
        if (formality == "formal") {
            return new FormalGreeterString();
        } else if (formality == "casual") {
            return new CasualGreeterString();
        } else if (formality == "intimate") {
            return new IntimateGreeterString();
        } else {
            return new NormalGreeterString();
        }
    }
}
