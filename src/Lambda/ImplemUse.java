package Lambda;

public class ImplemUse implements EngineeringInterface{

    @Override
    public String getInfo(String name) {
        return "Name is " + name;
    }

    static void main() {

        EngineeringInterface obj = new ImplemUse();

        System.out.println(obj.getInfo("Afaq"));
    }
}
