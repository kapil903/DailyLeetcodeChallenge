# Write your MySQL query statement below
select min(u.name) results from Users u join
(select user_id from MovieRating group by user_id having count(*) = (select max(cnt) from 
(select user_id, count(user_id) as cnt from MovieRating group by user_id) t) ) v on u.user_id = v.user_id
union all
-- select min(m.title) from Movies m join 
-- (select movie_id from MovieRating where created_at >= '2020-02-01' and created_at < '2020-03-01' group by movie_id having avg(rating) = (select max(avg_rating) from
-- (select movie_id, avg(rating) as avg_rating from MovieRating where created_at >= '2020-02-01' and created_at < '2020-03-01' group by movie_id) a ) ) c on c.movie_id = m.movie_id;
(select m.title results
from Movies m
join MovieRating mr on m.movie_id = mr.movie_id
where mr.created_at >= '2020-02-01'and mr.created_at < '2020-03-01'
group by m.movie_id, m.title
order by avg(mr.rating) desc, m.title asc
limit 1);