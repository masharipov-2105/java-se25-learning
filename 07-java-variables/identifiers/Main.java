public class Main{

    // coffee machine system
    public static void main(String[] args){

        String coffeeName = "Espresso";
        int coffeePrice = 18000;
        float $waterDegress = 92.5f;
        double waterVolume = 150;
        final int _MAX_WATER_DEGRESS = 100;

        System.out.println("name: " + coffeeName);
        System.out.println("price: " + coffeePrice);
        System.out.println("degress: " + $waterDegress + " C");
        System.out.println("volume: " + waterVolume + " ml");
        System.out.println("max degress: " + _MAX_WATER_DEGRESS + " C");
    }
}
