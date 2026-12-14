public class Main2{

    static final int DAY_HOUR = 24;
    static final int DAY_MINUTE = 1440;
    static final int DAY_SECOND = 86400;
    static final int HOUR_OF_MINUTE = 60;
    static final int HOUR_OF_SECOND = 3600;
    public static void main(String[] args){

        int seconds = 200000;

        int helper = seconds - day * DAY_SECOND;

        int day = seconds / DAY_SECOND;
        int hour = helper / HOUR_OF_SECOND;
        int minute = (helper % HOUR_OF_SECOND) / HOUR_OF_MINUTE;
        int second = (helper % HOUR_OF_SECOND) % HOUR_OF_MINUTE;

        System.out.println("day: " + day);
        System.out.println("hour: " + hour);
        System.out.println("minute: " + minute);
        System.out.println("second: " + second);
    }
}
