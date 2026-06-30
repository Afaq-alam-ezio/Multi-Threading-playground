package Lambda;

public class LambdaImplementationClass implements EngineeringInterface{

    @Override
    public String getInfo(String name) {
        return "name is " + name;
    }

    static void main() {

        LambdaImplementationClass obj = new LambdaImplementationClass();

        System.out.println(obj.getInfo("Afaq"));
    }
}
