Text File Analyzer

Project Overview

Text File Analyzer is a Java-based application designed to analyze text files and generate useful statistical information.

The application allows users to select a text file, calculate the total number of lines, words and characters, and identify the most frequently occurring words.

Programming Language

- Java

Technologies Used

- Java Swing
- Java File Handling
- HashMap
- Exception Handling
- Java Collections Framework

Main Features

1. Select a text file using a file chooser.
2. Count total lines.
3. Count total words.
4. Count total characters.
5. Identify the most frequently occurring words.
6. Display word frequency statistics.
7. Handle unreadable files.
8. Display clear error messages for unsupported files.

Project Structure

Text-File-Analyzer/

- TextAnalyzer.java
- WordFrequency.java
- README.md
- .github/workflows/java.yml

Java Classes

TextAnalyzer

Responsible for the graphical user interface, file selection, file reading and displaying analysis results.

WordFrequency

Responsible for counting words and calculating word frequencies using HashMap.

Data Structure Used

HashMap is used to store each word and its corresponding frequency.

How to Compile

javac TextAnalyzer.java WordFrequency.java

How to Run

java TextAnalyzer

A Java environment supporting Swing is required to display the graphical interface.

Developer

Prajwal S

Project Purpose

Academic Java Programming Project.
