This document shows sample commands and interactions with the CLI program.

## Running the program
# Compile
javac *.java

# Run
java App

### Sample Operations

# 1 Add Students
Choice: 1
Enter ID: 101
Enter RegNo: 328
Enter Name: Tarman
Enter Email: tarman@example.com
Added student: 328 - Tarman (tarman@example.com)

# 2 Add Course
Choice: 2
Enter Code: 101
Enter Title: Fundamentals in Java
Enter Credits: 3
Enter Instructor: Dr. Komaraswamy G
Enter Department: SCAI
Added course: 101 - Fundamentals in Java (3 credits)

# 3 Enroll Students
Choice: 3
Enter Student RegNo: 328
Enter Course Code: 101
Enrolled 328 in 101

# 4 Record Grade
Choice: 4
Enter Student RegNo: 328
Enter Course Code: 101
Enter Grade: A
Recorded grade A for 328 in 101

# 5 Print Transcript
Choice: 5
Enter Student RegNo: 328

=== Transcript for REG001 ===
Name: 328 - Tarman (tarman@example.com)
101 - Fundamentals in Java (3 credits) : A
GPA: 9.00

# 6 List Students
Choice: 6
---- Students ----
328 - Tarman (tarman@example.com)

# 7 List Courses
101 - Fundamentals in Java (3 credits)

# 8 Export Data
Choice: 8
Data exported to exports\export.txt
Backup created at backups\20250924_215231\export.txt




