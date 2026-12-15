# Java Data Types

Notes and a practice exercise from my Java SE learning journey (following the W3Schools structured roadmap).

## My Notes

Data types in Java are divided into two main kinds: **primitive types** and **non-primitive types**.

- **Primitive types** include `byte`, `short`, `int`, `float`, `double`, `long`, `char` and `boolean`. These are the simplest, elementary types we use every day.
- **Non-primitive types** include `String`, classes and other OOP elements. They will be covered in detail in later chapters. For now, the main focus is on primitive types.

### Type safety

In the flow of a program, the type of a variable generally cannot be changed. For example, after `int myVar = 12;` it is not possible to later write `myVar = "12";`. Otherwise, the compiler returns an error and stops. This is very important for safety.

However, if it is necessary, type widening is allowed: for example `int` to `float` or `double`, or `short` to `int`.

### Primitive vs. non-primitive

- Primitive types store the value directly and cannot accept `null`. This is the main difference from non-primitive types.
- Syntactically, primitive types are written with lowercase letters.
- Non-primitive types store values in the form of objects and have their own standard methods.

### Type casting

- Widening is done automatically: converting from a smaller type to a larger one is automatic and error-free.
- Converting from a larger type to a smaller one is also possible, but it is done manually. For example:

```java
long myVar = 120;
int myVar2 = (int) myVar;
```

- A primitive type cannot be converted directly and automatically to a non-primitive type like this. Methods have to be used for it.

---

## Practice Exercise: Bank Account Simulator

**Goal:** to practice choosing the right primitive types and converting between them (widening and casting).

### Code (`Main.java`)

```java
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
```

### Output

```
Account number: 1234567890123456
Balanse: 1500000.8
Monthly income: 15625.008
New balanse: 1515625.7578125
New balanse (int): 1515625
Missing value: 0.7578125
Account type: S (int) 83
VIP: true
short 32767 + 1 = -32768
0.1 + 0.2 = 0.30000000000000004
```

### Code Explanation

| Variable | Type | Why this type |
|---|---|---|
| `accountNumber` | `long` | The number `1234567890123456` is too large for `int`; the `l` suffix marks it as a `long` literal. |
| `balanse`, `monthlyIncome` | `float` | Decimal values; the `f` suffix marks a `float` literal. |
| `newBalanse`, `missingValue` | `double` | Decimal values with higher precision. |
| `newBalanseInt` | `int` | Result of casting `double` to `int`. |
| `accountType` | `char` | A single character (`'S'`). |
| `accountTypeNumber` | `int` | The `char` converted to its numeric (ASCII) code. |
| `isVIP` | `boolean` | A true/false value. |
| `a`, `b`, `c` | `short` | Used to demonstrate overflow. |
| `d1`, `d2`, `d3` | `double` | Used to demonstrate floating-point precision. |

### Short Analysis

- **Narrowing cast:** `(int) newBalanse` converts `1515625.7578125` to `1515625`. The fractional part is lost, and it is then calculated separately as `missingValue` (`0.7578125`).
- **`char` to `int`:** casting `'S'` to `int` gives its ASCII code, `83`.
- **`short` overflow:** `32767 + 1` is stored back into a `short` with a `(short)` cast and gives `-32768`.
- **`float` precision:** `balanse` was written as `1500000.75f` but printed as `1500000.8`, and `monthlyIncome` was printed as `15625.008`. `float` does not keep all the digits.
- **`double` precision:** `0.1 + 0.2` gives `0.30000000000000004`, not exactly `0.3`.
