package Lambda;

public class DirectShortestUsage{

    EngineeringInterface obj = name -> "Name is " + name;

    static void main() {

        DirectShortestUsage use = new DirectShortestUsage();
        System.out.println(use.obj.getInfo("Afaq"));            // double accessing done here
    }
}