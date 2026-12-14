# Java Constants (`final`)

## What I Learned

In Java, if a variable is assigned a value once in the source code and that value should not change during the rest of the program, we use the `final` keyword at the beginning of the variable declaration. As a result, the value stays unchanged throughout the program. If we try to change it, a compilation error is reported.

Such variables are called **constants**. They are usually named in uppercase letters. This is not mandatory, but it is a widespread convention among programmers.

Simple examples of values that make sense as constants are the number of seconds in a minute and a birth year.

- The number of seconds in a minute is a true constant, so it is correct to declare it with `static final`, using all uppercase letters and `_`.
- A birth year is also a constant, but it can be different for different people, so it is declared with `final`.

## Practice

### `Main1.java`: Days to hours, minutes and seconds

The program converts a number of days (3) into hours, minutes and seconds.

**Output:** 72 hours, 4320 minutes, 259200 seconds.

**Analysis:** The conversion values are declared as `static final` constants in uppercase, and the calculations use them instead of raw numbers. A possible improvement is to use more descriptive names, such as `HOURS_PER_DAY` instead of `DAY_HOUR`.

### `Main2.java`: Seconds to days, hours, minutes and seconds

The program breaks 200000 seconds down into days, hours, minutes and seconds using the `/` and `%` operators.

**Output:** 2 days, 7 hours, 33 minutes, 20 seconds.

**Analysis:** The result is correct and no `if` statements or loops are needed. Possible improvements are to store the remaining seconds in a separate variable to avoid repeating `seconds - day * DAY_SECOND`, to remove the unused constants `DAY_HOUR` and `DAY_MINUTE`, and to use clearer names, such as `SECONDS_PER_HOUR` instead of `HOUR_OF_SECOND`.
