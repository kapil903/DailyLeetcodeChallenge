# Write your MySQL query statement below
select a.student_id, a.student_name, a.subject_name, coalesce(b.attended_exams, 0) as attended_exams from 
(select s.student_id, s.student_name, t.subject_name from Students s cross join Subjects t order by s.student_id, t.subject_name) a
left join
(select student_id, subject_name, count(*) as attended_exams from Examinations group by student_id, subject_name order by student_id, subject_name) b on a.student_id = b.student_id and a.subject_name = b.subject_name order by a.student_id, a.subject_name;