public class wrapper {
    public static void main(String[] args) {

        // primitive values
        int a = 10;
        double b = 5.5;

        // converting primitive to object (Boxing)
        Integer objA = a;
        Double objB = b;

        // printing values
        System.out.println("Integer object: " + objA);
        System.out.println("Double object: " + objB);

        // converting object back to primitive (Unboxing)
        int x = objA;
        double y = objB;

        System.out.println("Primitive int: " + x);
        System.out.println("Primitive double: " + y);
    }
}
