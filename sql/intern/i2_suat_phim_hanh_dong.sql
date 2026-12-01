-- I2. Suất chiếu phim hành động từ 04/12 đến 06/12 (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;

--  Liệt kê các suất chiếu của phim thể loại ACTION bắt đầu từ 00:00:00 ngày 04/12/2026 đến trước 00:00:00 ngày 07/12/2026.
--  Cột kết quả: title (tên phim), room_name (tên phòng), start_time.
--  Sắp xếp: theo start_time tăng dần; cùng giờ thì theo room_name tăng dần.

SELECT m.title, r.name AS room_name, s.start_time 
FROM showtimes s 
JOIN movies m ON s.movie_id = m.id 
JOIN room r ON r.id = s.room_id
WHERE m.genre LIKE '%ACTION%' AND s.start_time >= '2026-12-04 00:00:00' AND s.start_time < '2026-12-07 00:00:00' 
ORDER BY s.start_time ASC, room_name ASC;
