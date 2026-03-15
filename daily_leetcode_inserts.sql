-- The following queries generate 12 fake problems with dates spread out to test pagination.
-- Using gen_random_uuid() to generate UUIDs for the primary key. If your PostgreSQL version is older than 13, you might need the pgcrypto extension enabled to use it, or use literal UUID strings.

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Two Sum', 'Easy', 'https://leetcode.com/problems/two-sum/', 'https://youtube.com/watch?v=1', 'Use HashMap to store seen numbers.', 'class Solution { ... }', '2026-03-01');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Add Two Numbers', 'Medium', 'https://leetcode.com/problems/add-two-numbers/', 'https://youtube.com/watch?v=2', 'Traverse both linked lists with a carry.', 'class Solution { ... }', '2026-03-02');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Longest Substring Without Repeating Characters', 'Medium', 'https://leetcode.com/problems/longest-substring-without-repeating-characters/', 'https://youtube.com/watch?v=3', 'Use sliding window and HashSet.', 'class Solution { ... }', '2026-03-03');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Median of Two Sorted Arrays', 'Hard', 'https://leetcode.com/problems/median-of-two-sorted-arrays/', 'https://youtube.com/watch?v=4', 'Binary search on the smaller array.', 'class Solution { ... }', '2026-03-04');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Longest Palindromic Substring', 'Medium', 'https://leetcode.com/problems/longest-palindromic-substring/', 'https://youtube.com/watch?v=5', 'Expand around center for each character.', 'class Solution { ... }', '2026-03-05');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Zigzag Conversion', 'Medium', 'https://leetcode.com/problems/zigzag-conversion/', 'https://youtube.com/watch?v=6', 'Simulate the zigzag process using an array of strings.', 'class Solution { ... }', '2026-03-06');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Reverse Integer', 'Medium', 'https://leetcode.com/problems/reverse-integer/', 'https://youtube.com/watch?v=7', 'Pop and push digits while checking for overflow.', 'class Solution { ... }', '2026-03-07');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'String to Integer (atoi)', 'Medium', 'https://leetcode.com/problems/string-to-integer-atoi/', 'https://youtube.com/watch?v=8', 'Handle spaces, signs, and overflow carefully.', 'class Solution { ... }', '2026-03-08');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Palindrome Number', 'Easy', 'https://leetcode.com/problems/palindrome-number/', 'https://youtube.com/watch?v=9', 'Reverse the second half of the number.', 'class Solution { ... }', '2026-03-09');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Regular Expression Matching', 'Hard', 'https://leetcode.com/problems/regular-expression-matching/', 'https://youtube.com/watch?v=10', 'Use dynamic programming.', 'class Solution { ... }', '2026-03-10');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Container With Most Water', 'Medium', 'https://leetcode.com/problems/container-with-most-water/', 'https://youtube.com/watch?v=11', 'Two pointers from both ends.', 'class Solution { ... }', '2026-03-11');

INSERT INTO daily_leetcode (id, title, difficulty, leetcode_url, video_url, intuition, solution_code, date_posted)
VALUES (gen_random_uuid(), 'Integer to Roman', 'Medium', 'https://leetcode.com/problems/integer-to-roman/', 'https://youtube.com/watch?v=12', 'Greedy approach from largest Roman numeral to smallest.', 'class Solution { ... }', '2026-03-12');
