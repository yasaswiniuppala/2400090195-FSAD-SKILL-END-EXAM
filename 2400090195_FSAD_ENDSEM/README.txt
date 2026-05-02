Project Name: 2400090195_FSAD_ENDSEM
Package: com.klef.fsad.exam
Database Name: fsadendexam
Database Used: H2 Embedded Database, so MySQL is NOT required.

How to Run:
1. Extract the zip file.
2. Open terminal or command prompt inside the project folder.
3. Run:
   mvn clean compile exec:java

Main Class:
com.klef.fsad.exam.ClientDemo

Implemented Requirements:
1. Movie entity class with ID, Name, Date, Status, Genre, Language, and Rating.
2. Insert records using persistent objects.
3. Update Movie Name and Status based on ID using HQL positional parameters.
4. Both classes are in package com.klef.fsad.exam.
5. Database name is fsadendexam.
