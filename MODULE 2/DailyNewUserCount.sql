SELECT 
    registration_date,
    COUNT(*) AS users_count
FROM Users
GROUP BY registration_date;