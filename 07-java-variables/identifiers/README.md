Java Identifiers
1. Understanding Identifiers

Identifiers are names used in Java source code for variables, methods, classes, interfaces, and other elements.

Identifiers should be unique within their applicable scope and must follow certain naming rules.

For example:

java
int a = 10;


Although this statement compiles without errors, the name a is abstract and does not clearly describe the variable's purpose. Therefore, using meaningful names or combinations of words is recommended.

Examples: maxSpeed, waterColor, messageHandler.

CamelCase is a commonly used naming convention in Java.

Naming Rules
Identifiers cannot start with numbers.
Spaces are not allowed.
Java keywords cannot be used as identifiers.
Identifiers can start with _ or $.
The same local variable name cannot be declared in overlapping scopes, but it can be reused in separate, non-overlapping code blocks.
2. Practical Exercise — Coffee Machine
java
public class Main {

    // coffee machine system
    public static void main(String[] args) {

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

Identifier Usage
Main — class name (UpperCamelCase).
coffeeName, coffeePrice, waterVolume — variable names (lowerCamelCase).
$waterDegress — demonstrates the use of $ at the beginning of an identifier.
_MAX_WATER_DEGRESS — constant name (UPPER_SNAKE_CASE).
