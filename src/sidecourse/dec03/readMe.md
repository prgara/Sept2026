Aggregate Functions
- Count
- SUM
- AVG
- MIN, MAX

Data types in SQL
- INT
- VARCHAR
- CHAR
- FLOAT
- DOUBLE
- BOOLEAN
- BIGINT
- DATE
- TIME
- DATETIME
- TIMESTAMP --- date & time which auto updates
- BLOB


create database pragra

constraints ---- set of rules for data to be inserted in a column


you can have 1 primary key but multiple unique columns

create a table in sept_batch db with your name (name, address, salary) and add atleast 2-3 records.

JOIN ---to fetch data from multiple table, we form the joins.

- INNER --- Return only rows where there is a match in both the tables.
- LEFT --- all rows from left table plus matching from right table.
- RIGHT --- all rows from right table plus matching from left table
- OUTER --- return all the rows from both the tables.

In mysql there is no option for FULL JOIN, use UNION with left & right to perform

use  employee_db;

select * from Student;
select * from Course;
select * from Enrollment;
describe Student;

SELECT s.student_name, c.course_name, e.grade, s.student_id from Student s
RIGHT JOIN
Enrollment e on e.student_id = s.student_id
RIGHT JOIN
Course c on e.course_id = c.course_id
UNION
SELECT s.student_name, c.course_name, e.grade, s.student_id from Student s
left JOIN
Enrollment e on e.student_id = s.student_id
LEFT JOIN
Course c on e.course_id = c.course_id;


Triggers
Stored procedure


find the second highest salary ...

