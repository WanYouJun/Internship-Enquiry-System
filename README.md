# Internship Enquiry System

A Java desktop program for viewing student internship records and scores. It uses pop-up menus built with Java Swing.

This was a two-person project. I built the Enquiry System in this repository. My teammate built the separate Admin System, which is not included.

## Features

- View all student internship records
- Search for a student to see their internship details and overall score
- Search for a company to see its number of interns and their average score
- Clear messages for blank, unknown or invalid input

## How scores work

Each mark is converted to a grade point, then weighted by the number of weeks it covers.

| Mark | Grade point |
| --- | --- |
| 80 and above | 4 |
| 70 to 79 | 3 |
| 60 to 69 | 2 |
| 50 to 59 | 1 |
| Below 50 | 0 |

## Classes

| Class | Purpose |
| --- | --- |
| `InternshipUser` | Starts the program and shows the main menu |
| `InternshipManagement` | Handles the enquiry menu and searches |
| `Student` | Stores a student's details and calculates their score |
| `Company` | Stores a company's details |

## How to run

You need JDK 11 or later.

```
cd CA1/CA1-MemberA
javac -d build src/CA1/*.java
java -cp build CA1.InternshipUser
```

All records are sample data.

