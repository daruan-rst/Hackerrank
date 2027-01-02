/*
    Enter your query here and follow these instructions:
    1. Please append a semicolon ";" at the end of the query and enter your query in a single line to avoid error.
    2. The AS keyword causes errors, so follow this convention: "Select t.Field From table1 t" instead of "select t.Field From table1 AS t"
    3. Type your code immediately after comment. Don't leave any blank line.
*/

WITH cte_difficulty_challenge (challenge_id, score) AS (
    SELECT c.challenge_id, c.score
    FROM Difficulty d
    INNER JOIN Challenges c
        ON d.difficulty_level = c.difficulty_level
)
SELECT h.hacker_id, h.name
FROM Submissions s
JOIN Hackers h
    ON h.hacker_id = s.hacker_id
JOIN cte_difficulty_challenge cdc
    ON cdc.challenge_id = s.challenge_id
WHERE s.score = cte_difficulty_challenge.score
GROUP BY h.hacker_id, h.name
HAVING COUNT(s.challenge_id) > 1
ORDER BY COUNT(s.challenge_id) DESC, h.hacker_id ASC;