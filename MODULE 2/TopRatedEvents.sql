SELECT 
    e.title,
    AVG(f.rating) AS avg_rating,
    COUNT(*) AS total_feedbacks
FROM Events e
JOIN Feedback f ON e.event_id = f.event_id
GROUP BY e.event_id, e.title
ORDER BY avg_rating DESC;