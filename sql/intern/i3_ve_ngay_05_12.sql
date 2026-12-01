-- I3. Vé đã xác nhận của các suất ngày 05/12/2026 (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;

--  Liệt kê các vé CONFIRMED của những suất chiếu bắt đầu trong ngày 05/12/2026 (từ 00:00:00 ngày 05/12 đến trước 00:00:00 ngày 06/12).
--  Cột kết quả: booking_id, full_name, title (tên phim), start_time (giờ chiếu), quantity.
--  Sắp xếp: theo start_time tăng dần; cùng giờ thì theo booking_id tăng dần.

SELECT b.id AS booking_id, c.full_name, m.title, s.start_time, b.quantity
FROM bookings b
JOIN showtimes s ON b.showtime_id = s.id
JOIN customers c ON c.id = b.customer_id
JOIN movies m ON m.id = s.movie_id
WHERE b.status = 'CONFIRMED' AND s.start_time >= '2026-12-05 00:00:00' AND s.start_time < '2026-12-06 00:00:00'
ORDER BY s.start_time ASC, b.id ASC;
