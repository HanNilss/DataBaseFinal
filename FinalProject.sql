drop schema if exists Real_Estate_Investment;
create schema Real_Estate_Investment;
drop database if exists Real_Estate_Investment;
CREATE DATABASE Real_Estate_Investment;
USE Real_Estate_Investment;

CREATE TABLE Mall (
    Mall_ID CHAR(5) NOT NULL PRIMARY KEY,
    mName VARCHAR(100) NOT NULL,
    Address VARCHAR(255) NOT NULL,
    Zip_Code CHAR(5) NOT NULL,
    City VARCHAR(100) NOT NULL,
    State VARCHAR(100) NOT NULL
);

CREATE TABLE Retailer (
    Retailer_ID CHAR(4) NOT NULL PRIMARY KEY,
    rName VARCHAR(100) NOT NULL,
    Discount_Rate DECIMAL(5,2) NOT NULL
);

CREATE TABLE Shop (
    Shop_ID CHAR(5) NOT NULL PRIMARY KEY,
    Mall_ID CHAR(5) NOT NULL,
    Retailer_ID CHAR(4),
    sName VARCHAR(100) NOT NULL,
    sqr_m DECIMAL(20,2) NOT NULL,
    Flat_Rental_Charge DECIMAL(20,2) NOT NULL,
    Sales_Revenue_Percentage DECIMAL(20,2) NOT NULL,
    FOREIGN KEY (Mall_ID) REFERENCES Mall(Mall_ID),
    FOREIGN KEY (Retailer_ID) REFERENCES Retailer(Retailer_ID) ON DELETE SET NULL
);

CREATE TABLE Income_and_Expenses (
    Record_ID CHAR(6) NOT NULL PRIMARY KEY,
    Shop_ID CHAR(5) NOT NULL,
    rDate DATE NOT NULL,
    Sales_Revenue DECIMAL(20,2) NOT NULL,
    Flat_Rental_Income DECIMAL(20,2) NOT NULL,
    Sales_Revenue_Percentage DECIMAL(20,2) NOT NULL,
    sqr_m DECIMAL(20,2) NOT NULL,
    Percentage_Income DECIMAL(20,2) GENERATED ALWAYS AS 
        (Sales_Revenue * (Sales_Revenue_Percentage / 100)) STORED,
    Scheduled_M_Expense DECIMAL(20,2) NOT NULL,
    Unscheduled_M_Expense DECIMAL(20,2) NOT NULL,
    Net_Income DECIMAL(20,2) GENERATED ALWAYS AS 
        ((Flat_Rental_Income + Percentage_Income - (Scheduled_M_Expense + Unscheduled_M_Expense)) / sqr_m) STORED,
    FOREIGN KEY (Shop_ID) REFERENCES Shop(Shop_ID)
);

INSERT INTO Mall (Mall_ID, mName, Address, Zip_Code, City, State)
VALUES 
('M001', 'Downtown Plaza', '123 Main St', '40202', 'Louisville', 'Kentucky'),
('M002', 'Riverview Center', '456 River Rd', '40207', 'Louisville', 'Kentucky'),
('M003', 'Greenwood Mall', '789 Oak St', '42104', 'Bowling Green', 'Kentucky'),
('M004', 'Lexington Square', '101 Central Ave', '40508', 'Lexington', 'Kentucky'),
('M005', 'Pine Crest Mall', '202 Forest Lane', '40475', 'Richmond', 'Kentucky');

INSERT INTO Retailer (Retailer_ID, rName, Discount_Rate)
VALUES 
('R001', 'Fashion Fiesta', 10.00),
('R002', 'Tech Hub', 5.50),
('R003', 'Home Style', 8.25),
('R004', 'Sports Galore', 12.00),
('R005', 'Book Haven', 7.50);

INSERT INTO Shop (Shop_ID, Mall_ID, Retailer_ID, sName, sqr_m, Flat_Rental_Charge, Sales_Revenue_Percentage)
VALUES 
('S001', 'M001', 'R001', 'Fashion Fiesta Downtown', 200.00, 2500.00, 5.00),
('S002', 'M002', 'R002', 'Tech Hub Riverview', 300.00, 3500.00, 6.00),
('S003', 'M003', 'R003', 'Home Style Greenwood', 150.00, 2000.00, 4.50),
('S004', 'M004', 'R004', 'Sports Galore Lexington', 400.00, 4500.00, 7.00),
('S005', 'M005', NULL, 'Book Haven Richmond', 250.00, 3000.00, 5.50);

INSERT INTO Income_and_Expenses (Record_ID, Shop_ID, rDate, Sales_Revenue, Flat_Rental_Income, Sales_Revenue_Percentage, sqr_m, Scheduled_M_Expense, Unscheduled_M_Expense)
VALUES 
('I0001', 'S001', '2024-12-01', 10000.00, 2500.00, 5.00, 200.00, 500.00, 300.00),
('I0002', 'S002', '2024-12-01', 15000.00, 3500.00, 6.00, 300.00, 700.00, 400.00),
('I0003', 'S003', '2024-12-01', 8000.00, 2000.00, 4.50, 150.00, 300.00, 200.00),
('I0004', 'S004', '2024-12-01', 20000.00, 4500.00, 7.00, 400.00, 900.00, 600.00),
('I0005', 'S005', '2024-12-01', 12000.00, 3000.00, 5.50, 250.00, 400.00, 300.00);

DELIMITER &&
CREATE PROCEDURE ShowAnyTable(IN tableName VARCHAR(255))
BEGIN
    SET @query = CONCAT('SELECT * FROM ', tableName);
    PREPARE stmt FROM @query;
    EXECUTE stmt;
    DEALLOCATE PREPARE stmt;
END &&
DELIMITER ;

DELIMITER &&
CREATE PROCEDURE MostProfitableShop()
BEGIN
    SELECT s.Shop_ID, s.sName, MAX(ie.Net_Income) AS Highest_Profit
    FROM Income_and_Expenses ie
    JOIN Shop s ON s.Shop_ID = ie.Shop_ID
    GROUP BY s.Shop_ID
    ORDER BY Highest_Profit DESC
    LIMIT 1;
END &&
DELIMITER ;

DELIMITER &&
CREATE PROCEDURE ShopsPerMall()
BEGIN
    SELECT m.Mall_ID, m.mName, COUNT(s.Shop_ID) AS Shop_Count
    FROM Mall m
    LEFT JOIN Shop s ON m.Mall_ID = s.Mall_ID
    GROUP BY m.Mall_ID;
END &&
DELIMITER ;

DELIMITER &&
CREATE PROCEDURE RetailerWithGreatestDiscount()
BEGIN
    SELECT r.Retailer_ID, r.rName, r.Discount_Rate
    FROM Retailer r
    ORDER BY r.Discount_Rate DESC
    LIMIT 1;
END &&
DELIMITER ;

DELIMITER &&
CREATE PROCEDURE TotalRevenueByShop(IN p_Shop_ID CHAR(5), OUT p_TotalRevenue DECIMAL(20,2))
BEGIN
    SELECT SUM(Sales_Revenue) 
    INTO p_TotalRevenue
    FROM Income_and_Expenses
    WHERE Shop_ID = p_Shop_ID;

    IF p_TotalRevenue IS NULL THEN
        SET p_TotalRevenue = 0;
    END IF;
END &&
DELIMITER ;