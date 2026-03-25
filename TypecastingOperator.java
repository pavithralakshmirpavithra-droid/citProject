public class TypecastingOperator {
    
    public static void main(String[] args) {
        double d=9.78;
        int num = (int) d;
        System.out.println("Double value before conversion: " +d);
        System.out.println("After explicit type conversion: "+num);
        int x=90;
        double n=x;
        System.out.println("Double value before conversion: " +x);
        System.out.println("After implicit type conversion: "+n);

    }
}
