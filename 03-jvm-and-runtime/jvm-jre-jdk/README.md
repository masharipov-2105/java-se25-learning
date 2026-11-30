# JVM, JRE and JDK

**JVM** stands for Java Virtual Machine. It is a tool at the lowest level that works with `.class` files, meaning bytecode. With the help of the JVM and its internal components, bytecode is executed by the processor.

**JRE** stands for Java Runtime Environment. It is considered a separate, independent software package, which is generally used by ordinary users rather than developers. This software provides the means to run Java files and JAR archive applications. It includes the JVM and standard libraries. It does not include tools for creating and compiling Java programs.

**JDK** stands for Java Development Kit. It is considered the largest package and includes the JVM and JRE, as well as development tools. In other words, we can say that the JDK is the largest package. It can be distinguished from the JRE and JVM by the fact that it includes tools for compiling code written as plain text into bytecode and generating `.class` files.

The general workflow is as follows: first, a plain text file with the `.java` extension is created, and Java code is written inside it.

Then, the `javac` tool converts that text file into a `.class` file. After that, the `.class` file can be executed using the `java` tool.

Simply put, the sequence `javac Main.java` followed by `java Main` covers the process of compiling and running a program.

## First Java Program

`Main.java` is our first Java program. It is the traditional "Hello World" program, which prints the text `Hello World!` to the console.
