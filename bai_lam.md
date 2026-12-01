# Bài làm CinemaBox – Database + Backend

Họ tên: Nguyễn Duy Quang Nhật
Mã sinh viên: N24DTCN119
Lớp: HCM-KS24-CNTT1

## Pha 1 (không dùng AI)

Tự đánh dấu phần đã xong trước mốc 1 (chỉ để GV tham khảo, không thay cho kết quả chấm):

- [ ] I1  - [ ] I2  - [ ] I3  - [ ] Endpoint GET /api/movies/{id}/showtimes
- [ ] F1  - [ ] F2  - [ ] F3  - [ ] API khách hàng (tạo, xem, danh sách, validate, lỗi)

Ghi chú (nếu có):

## Pha 2 (được dùng AI)

### Cách bạn chống bán vượt số ghế khi nhiều người đặt cùng lúc

Mỗi lần đặt vé sẽ khóa dòng suất chiếu bằng `PESSIMISTIC_WRITE` trong transaction. Request cùng suất phải chờ nhau, nên kiểm tra số ghế xong mới thanh toán và trừ ghế, không bị bán vượt. Tôi đã kiểm tra luồng đặt bình thường và ghế sau khi thanh toán lỗi bằng test; chưa viết test nhiều luồng

### Cách bạn hoàn tác khi thanh toán lỗi

Gọi cổng thanh toán trước khi sửa số ghế hoặc lưu vé. Nếu cổng từ chối, exception làm transaction kết thúc và dữ liệu không đổi

### Test bạn đã viết (tên lớp, tên test, mỗi test kiểm tra điều gì)

- `BookingApiTest.createsConfirmedBookingAndAppliesGoldDiscount`: tạo vé, kiểm tra giảm giá GOLD và số ghế
- `BookingApiTest.failedPaymentDoesNotChangeSeatsOrCreateConfirmedBooking`: cổng từ chối, ghế và vé CONFIRMED không đổi
- `BookingApiTest.insufficientSeatsReturnsConflictWithoutChangingSeats`: hết ghế thì trả 409
- `BookingApiTest.invalidBookingReturnsValidationDetails`: dữ liệu sai trả 400 có details

### Nhật ký dùng AI

| # | Bạn hỏi AI điều gì | AI gợi ý gì | Bạn giữ / sửa / bỏ, vì sao |
|---|---|---|---|
| 1 | Làm API đặt vé sao cho không bán vượt ghế? | Khóa dòng suất chiếu trong transaction trước khi kiểm tra ghế. | Giữ cách khóa này; đơn giản và các request cùng suất phải lần lượt kiểm tra. |
| 2 | Thanh toán lỗi thì tránh lưu vé và trừ ghế thế nào? | Gọi cổng trước, chỉ lưu vé và trừ ghế sau khi thanh toán thành công. | Giữ cách này; test `failedPaymentDoesNotChangeSeatsOrCreateConfirmedBooking` đã kiểm tra ghế và số vé CONFIRMED sau khi bị từ chối. |
