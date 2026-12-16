public class Main{

    public static void main(String[] args){

        byte byteNumberMax = 127;
        short shortNumberMax = 32767;
        int intNumberMax = 2147483647;
        long longNumberMax = 9_223_372_036_854_775_807L;

        float floatNumber = 1.0f / 3;
        double doubleNumber = 1.0d / 3;

        //overflow example
        byte num1 = 127;
        byte num2 = (byte) (num1 + 1);

        System.out.println("byte number max: " + byteNumberMax);
        System.out.println("short number max: " + shortNumberMax);
        System.out.println("int number max: " + intNumberMax);
        System.out.println("long number max: " + longNumberMax);
	System.out.println("float number: " + floatNumber);
        System.out.println("double number: " + doubleNumber);
        System.out.println("overflow example byte 127 + 1 = " + num2);
    }
}
