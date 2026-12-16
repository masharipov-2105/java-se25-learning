# Java Numbers

## Primitive Types

Java has several primitive types for representing numbers, divided into two groups: types for whole numbers and types for decimal numbers.

### Whole Numbers

- `byte` — the smallest in memory. Range: -128 to 127. Assigning a value outside the range causes a compilation error; arithmetic that overflows the range produces a wrong value (overflow).
- `short` — next after `byte`. Range: -32,768 to 32,767. Same overflow behavior.
- `int` — the most commonly used, default whole number type.
- `long` — the largest whole number type. Syntax: suffix `L` at the end of the number.

### Decimal Numbers

- `float` — smaller in memory, ~6-7 digits of precision. Syntax: suffix `f` at the end (e.g. `3.1415f`).
- `double` — ~15-16 digits of precision, more reliable than `float`, safer for scientific calculations. Suffix `d` is optional (e.g. `3.14d` or `3.14`), but recommended for clarity and safety.

## Overflow

Assigning a value outside a type's range causes a compilation error. Arithmetic that exceeds the range causes overflow — the value wraps around (e.g. `byte` 127 + 1 = -128).

## Practice: Number Explorer

A small program demonstrating type limits, overflow, and precision differences.

```java
public class Main {

    public static void main(String[] args) {

        byte byteNumberMax = 127;
        short shortNumberMax = 32767;
        int intNumberMax = 2147483647;
        long longNumberMax = 9_223_372_036_854_775_807L;

        float floatNumber = 1.0f / 3;
        double doubleNumber = 1.0d / 3;

        // overflow example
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
```

## Code Overview

- Demonstrates `MAX_VALUE`-like limits for `byte`, `short`, `int`, `long` using literal values.
- `long` literal uses underscores and the `L` suffix.
- `float` uses the `f` suffix; `double` uses the optional `d` suffix.
- `1.0f / 3` vs `1.0d / 3` shows the precision difference between `float` and `double`.
- Overflow: `byte` 127 + 1 wraps to -128. The `(byte)` cast is required because `byte + int` promotes to `int`.
