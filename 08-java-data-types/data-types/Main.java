public class Main{

    public static void main(String[] args){

        long accountNumber = 1234567890123456l;
        float balanse = 1500000.75f;
        float monthlyIncome = 15625.0078125f;
        double newBalanse = 1515625.7578125;
        int newBalanseInt = (int) newBalanse;
        double missingValue = newBalanse - (double) newBalanseInt;
        char accountType = 'S';
        int accountTypeNumber = (int) accountType;
        boolean isVIP = true;
        short a = 32767,b = 1, c;
        double d1 = 0.1, d2 = 0.2, d3;

        c = (short) (a + b); // short
        d3 = d1 + d2; //double

        System.out.println("Account number: " + accountNumber);
        System.out.println("Balanse: " + balanse);
        System.out.println("Monthly income: " + monthlyIncome);
        System.out.println("New balanse: " + newBalanse);
        System.out.println("New balanse (int): " + newBalanseInt);
        System.out.println("Missing value: " + missingValue);
        System.out.println("Account type: " + accountType + " (int) " + accountTypeNumber);
        System.out.println("VIP: " + isVIP);
        System.out.println("short " + a + " + " + b + " = " + c);
        System.out.println(d1 + " + " + d2 + " = " + d3);
    }
}
