# JVM Internal Mechanisms

## Interpreter and JIT Compiler

The JVM uses two main mechanisms to execute bytecode: the Interpreter and the JIT Compiler.

- **Interpreter:** Reads JVM bytecode instructions and executes them directly by interpreting each instruction.
- **JIT Compiler:** Converts bytecode into machine code, which is then executed by the CPU.

The main difference is that the Interpreter executes bytecode instructions through interpretation, whereas the JIT Compiler first translates bytecode into machine code and then executes it.

## Practical Observation

The following commands were used to inspect the compiled `Main.class` file:

```bash
javap -c Main
```

Displays the bytecode instructions of the methods in the class.

```bash
javap -v Main
```

Displays detailed information about the class file, including its bytecode-related information and instructions.

These commands helped me observe the compiled class file and understand how Java source code is represented in bytecode.
