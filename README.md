# Letter Frequency Counter
 
A command-line tool written in Java that analyzes a string and counts how many times each letter of the alphabet appears. Built to demonstrate working with strings and characters at a low level.
 
## How to Run
 
```bash
javac test.java
java test
```
 
## How It Works
 
- Enter any string and the program converts it to uppercase
- Each character is checked and mapped to an index using its ASCII value
- Non-letter characters are ignored
- The count for each letter A–Z is printed
 
## Example
 
```
Enter a String:
Hello World
 
A: 0
B: 0
C: 0
D: 1
E: 1
...
L: 3
...
```
 
## What I Learned
 
- How strings are made up of individual characters and how to iterate through them with `charAt()`
- How ASCII values work and how to map a character to an array index using simple arithmetic (`c - 65`)
- How to use an array as a frequency counter - each index represents a letter, each value represents its count
- How to filter characters by checking their ASCII range to ignore spaces, numbers, and symbols
