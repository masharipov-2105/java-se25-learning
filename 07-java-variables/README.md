Java Variables
1. Theoretical Concepts

A variable is a container used to store values. Variables are fundamental concepts not only in Java but also in other programming languages.

Commonly used Java data types:

String — used to store text. Values are written inside double quotes (" ").
int — used to store whole numbers.
float — used to represent floating-point numbers.
double — used to represent decimal numbers with higher precision.
char — used to store a single character. Values are written inside single quotes (' ').
boolean — represents one of two logical values: true or false.
Variable Declaration and Initialization

A variable can be declared and initialized at the same time:

java
<type> <variableName> = <value>;


It is also possible to declare a variable first and assign a value later:

java
<type> <variableName>;
<variableName> = <value>;


When a new value is assigned to a variable, the previous value is replaced.

java
int a = 15;
a = 20;

System.out.println(a); // 20

The final Keyword

If we do not want a variable's value to change, we can use the final keyword.

java
final int a = 20;
a = 15; // Compilation error


A variable declared with final cannot be reassigned.

2. Independent Practical Work

As part of this lesson, I created a Java program using different data types to store student information.

Main.java
java
public class Main {

    public static void main(String[] args) {

        String firstName, lastName;
        int age;
        double height;
        float weight;
        char gender;
        boolean isStudent;
        final int studentID;

        firstName = "Farida";
        lastName = "Yusupova";
        age = 20;
        height = 120.7;
        weight = 55.4f;
        gender = 'f';
        isStudent = true;
        studentID = 12243;

        System.out.println("firstName = " + firstName);
        System.out.println("lastName = " + lastName);
        System.out.println("height = " + height);
        System.out.println("weight = " + weight);
        System.out.println("gender = " + gender);
        System.out.println("isStudent = " + isStudent);
        System.out.println("studentID = " + studentID);
    }
}

Code Analysis
String was used to store the student's first and last names.
int was used to represent the student's age.
double was used to store the student's height.
float was used to represent the student's weight.
char was used to represent gender with a single character.
boolean was used to represent the student's status.
final int was used to declare a constant student ID.
System.out.println() was used to display variable values in the terminal.
Output

The program was successfully compiled and executed.

text
firstName = Farida
lastName = Yusupova
height = 120.7
weight = 55.4
gender = f
isStudent = true
studentID = 12243

Conclusion

In this lesson, I learned how to declare variables, assign values, use different data types, and create constants using the final keyword in Java. I reinforced these concepts by writing and executing an independent Java program.
