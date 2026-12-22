# Java `char` Primitive Type

## My Understanding

`char` is one of the primitive types in Java, mainly used to represent characters. It lets us use any character from the ASCII table; more precisely, it can express any character. In particular, we can print a character based on its number in the table, or, the other way round, find out a character's number in the table.

You might wonder why this is needed in a real project. I personally used `char` in a console calculator program, in the logic for choosing the operator. It is a necessary and important type. I have not yet used it in more complex projects, but I know that learning it is important.

> **Note:** `char` is not limited to ASCII. It is a 16-bit UTF-16 code unit (values 0 to 65535). ASCII covers only the first 128 of them. Some characters, such as emoji, do not fit into a single `char` and take two.

## Practice: Simple Character Shift

```java
public class Main {

    public static void main(String[] args) {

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

        String result = String.valueOf(ch1) + String.valueOf(ch2) + String.valueOf(ch3) + String.valueOf(ch4);

        System.out.println("text: " + text);
        System.out.println("move: " + move);
        System.out.println("result: " + result);
    }
}
```

Output:

```
text: Java
move: 3
result: Mdyd
```

## Code Overview

The program encrypts a 4-letter word by shifting each character 3 positions forward.

1. `charAt()` takes each character from the string.
2. Each character is converted to its numeric code.
3. The shift value is added, and `(char)` turns the number back into a character.
4. `String.valueOf()` converts the characters to strings, which are joined into the result.

**Limitations:** the program works with the first 4 characters only (shorter text causes an error), and letters do not wrap around from `z` to `a`.
