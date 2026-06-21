

-- Create the stocks table matching your Java entity
USE stockSymbol;
CREATE TABLE stocks (
    id BIGINT NOT NULL AUTO_INCREMENT,
    symbol VARCHAR(10) NOT NULL,
    company_name VARCHAR(100) NOT NULL,
    current_price DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (id),
    UNIQUE KEY unique_symbol (symbol)
);
INSERT INTO stocks (symbol, company_name, current_price) VALUES 
('GS', 'The Goldman Sachs Group, Inc.', 400.00),
('AAPL', 'Apple Inc.', 175.50),
('MSFT', 'Microsoft Corporation', 420.25),
('TSLA', 'Tesla, Inc.', 180.10),
('NVDA', 'NVIDIA Corporation', 850.75),
('AMZN', 'Amazon.com, Inc.', 178.00);