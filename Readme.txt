Project: QLOCKTWO – Step 1: Time Retrieval & Basics
Author: Ali Lejdaini


Description:
This Java program retrieves the current system time using the java.time.LocalTime
library and displays it in HH:mm format. The display automatically updates every
minute so that only one current time is shown on the screen.

To keep the console output clean, the program includes a clearConsolePortable()
method. It detects the operating system and clears the screen appropriately:
on Windows it uses the "cls" command, and on other systems it uses ANSI escape
codes. If console clearing is not supported, it simply prints blank lines as
a fallback.

How to run:
1. Open a terminal in the project root directory.
2. Compile:
   javac -encoding UTF-8 -d . src\time\QlockTwoBasic.java
3. Run:
   java -cp . time.QlockTwoBasic
4. Stop the program with Ctrl + C.


2/ QLOCKTWO -- Time-to-Words Conversion

## Overview

In this part of the QLOCKTWO project, I extended the previous "Time
Retrieval & Basics" version of the clock so that it displays the current
time in English words. The program now converts the numeric time (for
example 14:07) into natural phrases such as:

-   TWO O'CLOCK
-   FIVE PAST TWO
-   HALF PAST FIVE
-   TWENTY FIVE TO TEN

## How it works

1.  **Time Retrieval** The program reads the current time using
    `LocalTime.now()` from Java's time API.

2.  **Rounding to 5 Minutes** QLOCKTWO works in 5-minute steps. The
    minutes are rounded to the nearest multiple of 5 using:

        int rounded = ((minute + 2) / 5) * 5;
        if (rounded == 60) rounded = 0;

    This ensures that 3--4 minutes round to 5, 8--9 round to 10, etc.

3.  **Conversion to Words (TimeToWords class)**

    -   Converts hours from 24h format to 12h format (0 → 12).
    -   Decides whether the phrase should use "PAST" or "TO".
    -   Uses fixed word phrases such as FIVE PAST, QUARTER PAST, HALF
        PAST, QUARTER TO, etc.
    -   Uses "TO" phrases when the rounded minutes are above 30 (for
        example 35 → 25 TO next hour).
    -   Returns a final string like "HALF PAST FIVE" or "QUARTER TO
        TEN".

4.  **Display Logic** The main program (`QlockStep1Clean`) prints:

    -   The numeric time (`IT IS 14:05`)
    -   The text time (`FIVE PAST TWO`) The screen updates only when the
        phrase changes.

## Files

-   **QlockStep1Clean.java** -- Handles the real-time loop and printing
    to the console.
-   **TimeToWords.java** -- Contains the logic for converting hours and
    minutes into English text.

## Example Output

    IT IS 09:00
    NINE O'CLOCK

    IT IS 09:05
    FIVE PAST NINE

    IT IS 09:30
    HALF PAST NINE

    IT IS 09:35
    TWENTY FIVE TO TEN

## What I learned

-   How to round numbers to the nearest 5 using integer arithmetic.
-   How to convert between 24-hour and 12-hour time.
-   How to structure a program so that the logic and the display are
    separated.
-   How to build helper functions and combine them to form readable,
    maintainable code.
