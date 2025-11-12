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
