public class Main{

    public static void main(String[] args){

        String text = "Java";
	int move = 3;
        int num1, num2, num3, num4;
	char ch1, ch2, ch3, ch4;

        num1 = (int) text.charAt(0);
        num2 = (int) text.charAt(1);
	num3 = (int) text.charAt(2);
        num4 = (int) text.charAt(3);

	ch1 = (char) (num1 + move);
	ch2 = (char) (num2 + move);
	ch3 = (char) (num3 + move);
	ch4 = (char) (num4 + move);

	String result =  String.valueOf(ch1) + String.valueOf(ch2) + String.valueOf(ch3) + String.valueOf(ch4);

	System.out.println("text: " + text);
	System.out.println("move: " + move);
	System.out.println("result: " + result);
    }
}
