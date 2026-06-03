SELECT u.user_id, u.full_name
FROM Users u
LEFT JOIN Registrations r 
ON u.user_id = r.user_id
AND r.registration_date >= DATE_SUB(CURDATE(), INTERVAL 90 DAY)
WHERE r.user_id IS NULL;