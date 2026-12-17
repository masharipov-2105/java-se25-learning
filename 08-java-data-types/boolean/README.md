# Java Boolean Data Type

## My Understanding

Today's topic is the boolean data type in Java. In programming, we sometimes have to work with one of two states, for example true/false, off/on, and so on. For such situations, Java has the `boolean` primitive type, and it can represent only 2 logical values: `true` and `false`.

Actually, `boolean` is needed to express more complex logical expressions, but we will learn about this in more detail in later lessons. Today was a general introduction. In general, a statement looks like this:

```java
boolean javaIsFun = true;
```

## Code Overview

```java
public class Main{

    public static void main(String[] args){

        boolean isJavaInteresting = true;
        boolean doFishFly = false;

        System.out.println("is java interesting: " + isJavaInteresting);
        System.out.println("do fish fly: " + doFishFly);
    }
}
```

- Two `boolean` variables are declared: `isJavaInteresting` with the value `true`, and `doFishFly` with the value `false`.
- Each value is printed with `System.out.println`, using `+` to join the text and the variable.

**Output:**

```
is java interesting: true
do fish fly: false
```
