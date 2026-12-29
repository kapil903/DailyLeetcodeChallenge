# Write your MySQL query statement below
select machine_id, round(avg((diff - timestamp)), 3) as processing_time from
(select machine_id, process_id, timestamp, lead(timestamp, 1) over (partition by machine_id, process_id order by timestamp) as diff from Activity) t where diff is not null group by machine_id;