CREATE DATABASE farm_dev_db CHARACTER SET utf8 COLLATE utf8_bin;
CREATE USER 'devadmin'@'%' IDENTIFIED BY 'Test@123';

GRANT ALL PRIVILEGES ON farm_dev_db.* TO 'devadmin'@'%' WITH GRANT OPTION;

--REVOKE ALL PRIVILEGES ON farm_dev_db.* FROM 'farm_dev_db'@'%';

--SET PASSWORD FOR 'farm_dev_db'@'localhost' = 'Test@123';

--RENAME USER 'farm_dev_db'@'%' TO 'farm_dev_db'@'127.0.0.1';