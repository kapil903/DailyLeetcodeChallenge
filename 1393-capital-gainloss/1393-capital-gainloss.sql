# Write your MySQL query statement below
select stock_name, sum(price) as capital_gain_loss from 
(select stock_name, case when operation = 'Sell' then price else -price end as price from Stocks) t
group by stock_name;