USE EventDB;
SELECT u.user_id, u.full_name, u.city
FROM Users u
LEFT JOIN Registrations r 
    ON u.user_id = r.user_id 
    AND r.registration_date >= DATE_SUB(CURDATE(), INTERVAL 90 DAY)
WHERE r.user_id IS NULL;
SELECT 
    event_id,
    COUNT(*) AS session_count
FROM Sessions
WHERE TIME(start_time) BETWEEN '10:00:00' AND '12:00:00'
GROUP BY event_id;