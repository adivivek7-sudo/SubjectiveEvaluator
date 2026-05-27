HOW TO RUN

1. Install Java and MySQL

2. Run database.sql in MySQL

3. Download mysql connector jar:
mysql-connector-j-9.3.0.jar

4. Put jar inside lib folder

5. Compile:
javac -cp ".;lib/mysql-connector-j-9.3.0.jar" src/*.java

6. Run:
java -cp ".;lib/mysql-connector-j-9.3.0.jar;src" Main
