public class Main1{

    static final int DAY_HOUR = 24;
    static final int DAY_MINUTE = 1440; // 24 * 60
    static final int DAY_SECOND = 86400; // 24 * 60 * 60

    public static void main(String[] args){

        int day = 3;

        System.out.println("days: " + day);
        System.out.println("hours: " + (day * DAY_HOUR));
        System.out.println("minutes: " + (day * DAY_MINUTE));
        System.out.println("seconds: " + (day * DAY_SECOND));
    }
}
