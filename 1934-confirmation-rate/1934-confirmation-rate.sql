# Write your MySQL query statement below
select s.user_id, coalesce(u.confirmation_rate, 0) as confirmation_rate from Signups s left join 
(select user_id, round(sum(score) / count(user_id), 2) as confirmation_rate from 
(select user_id, case when action = 'confirmed' then 1 else 0 end score from Confirmations) t group by user_id) u on s.user_id = u.user_id;