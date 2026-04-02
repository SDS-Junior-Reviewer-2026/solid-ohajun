package greeter;

public class Greeter implements GreeterString{
    String formality;

    public String greet() {
        GreeterString greeterString = GreeterFactory.create(formality);
        return greeterString.greet();
    }

    public void setFormality(String formality) {
        this.formality = formality;
    }
}