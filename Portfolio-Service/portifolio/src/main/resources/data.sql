USE portfolio;
-- ==========================================
-- TEST CASE 1: The Wealthy Trader (Has Cash & Stocks)
-- ==========================================
INSERT INTO user_portfolios (id, user_id, balance) 
VALUES (1, 'sai_deepak_01', 50000.00);

-- Give sai_deepak_01 some initial stock holdings linked via portfolio_id = 1
INSERT INTO asset_holdings (symbol, quantity, portfolio_id) 
VALUES 
('AAPL', 10, 1),  -- Owns 10 shares of Apple
('TSLA', 5, 1);   -- Owns 5 shares of Tesla

-- ==========================================
-- TEST CASE 2: The New User (Has Cash, No Stocks)
-- ==========================================
INSERT INTO user_portfolios (id, user_id, balance) 
VALUES (2, 'new_trader_99', 10000.00);

-- ==========================================
-- TEST CASE 3: The Broke User (No Cash, No Stocks)
-- ==========================================
INSERT INTO user_portfolios (id, user_id, balance) 
VALUES (3, 'broke_investor', 0.00);