
CREATE USER 's7'@'%' IDENTIFIED BY 's7';
GRANT ALL ON s7.*  TO 's7'@'%';
GRANT ALL ON mysql.proc TO 's7'@'%';