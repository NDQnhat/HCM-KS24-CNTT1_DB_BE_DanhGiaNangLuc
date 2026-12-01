-- I1. Phim dành cho khán giả từ 16 tuổi (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;

--  Liệt kê các phim có age_rating là T16 hoặc T18
--  Cột kết quả: title, age_rating, duration_min.
--  Sắp xếp: theo age_rating giảm dần (T18 trước T16); cùng phân loại thì theo title tăng dần.
SELECT title, age_rating, duration_min
FROM movies
WHERE age_rating IN ('T16', 'T18')
ORDER BY age_rating DESC, title ASC;