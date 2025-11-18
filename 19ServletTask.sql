create database userdetail19;
use userdetail19;
create table userdetail(uid int,uname varchar(30),pwd varchar(30),urole varchar(30),unum long,uloc varchar(30));
INSERT INTO userdetail (uid, uname, pwd, urole, unum, uloc) VALUES
(1, 'subhash', 'sub123', 'admin', 9876543210, 'Chennai'),
(2, 'karthik', 'kar123', 'user', 9786543210, 'Bangalore'),
(3, 'priya', 'pri123', 'admin', 9123456780, 'Hyderabad'),
(4, 'rahul', 'rah123', 'user', 9098765432, 'Mumbai'),
(5, 'shalini', 'sali123', 'user', 9023455672, 'Chennai');
select * from userdetail;