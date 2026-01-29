public class Main {
    public static void main(String[] args) {

        Calculator cal = new Calculator();
		
        int value1 =cal.add(4,6);
        System.out.println("Add : "+ value1);
		
        int value2 =cal.multiply(4,6);
        System.out.println("Multiply : "+ value2); 
		
        int value3 =cal.square  (4);
        System.out.println("Square : "+ value3);

        int result1 = cal.square(cal.add(cal.multiply(3,4),cal.multiply(5,7)));
        System.out.println("Formula1 : "+result1);

        int result2 =cal.add(cal.square(cal.add(4,7)),cal.square(cal.add(8,3)));
        System.out.println("Formula2 : "+result2);

    }
}
