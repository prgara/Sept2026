Database --- It is an organized collection of data stored and accessed electronically. 

Types of DBs
- Relational --- tables with rows & col --- MySql, PostgreSql, Oracle ---- Structured Data 
- NoSql --- Documents, key-value pair ---- MongoDb, Redis  ---- Unstructured data

SQL -- Structured Query Language -- language which is used to communicate with relational dbs.

RDBMS -- Relational DB management system --- manage relational DBs.

SQL categories
- DDL --- Data definition Language --- define the db structure --- create, alter, drop
- DML --- Data manipulation Language --- manage data --- select, insert, update , del
- DCL --- Data control language --- manage permissions --- grant, revoke
- TCL --- Transaction control language --- Manage transaction --- COMMIT, ROLLBACK



Db --- Table ---- Rows & col


use dbName; ----- select the db

show tables; --- show all the tables in selected db.

drop database sept_batch1; --- delete  the table

create database sept_batch1; --- create a db.

select * from employees; --- return all the records form the table

select name, id, address,salary from employees; --- get specific col

select distinct gender from employees; --- get unique records.

SELECT * from employees limit 40 offset 80;

SELECT * from employees order by name ;  --- sort by ascending

SELECT * from employees order by name DESC; --- sort by descending

AND OR

try out all the commands ....

where clause operators
- = equal to
- != not equal to
- < >, <=, >=
- Between 
- IN --- match any in the list
- LIKE






