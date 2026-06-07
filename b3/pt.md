Phần 1 - Phân tích logic
Hạn chế của cơ chế hiện tại

Giả sử hiện tại hệ thống có:

RefreshTokenService
RefreshTokenRepository

và khi logout chỉ thực hiện:

delete(refreshToken)
Vấn đề 1: Chỉ xóa 1 token

Ví dụ:

Thiết bị	Refresh Token
Điện thoại	RT1
Laptop	RT2
Tablet	RT3

Người dùng logout trên điện thoại:

RT1 bị xóa
RT2 vẫn còn
RT3 vẫn còn

=> Các thiết bị khác vẫn tiếp tục hoạt động.

Vấn đề 2: Không định danh thiết bị

Entity hiện tại:

id
token
expiryDate
user

Không biết token thuộc thiết bị nào.

Hệ thống không thể:

Logout riêng laptop
Logout riêng điện thoại
Quản lý phiên đăng nhập
Vấn đề 3: Không dọn dẹp token hết hạn

Ví dụ:

100.000 token đã hết hạn

vẫn nằm trong database.

Hậu quả:

Tăng dung lượng DB
Query chậm
Khó quản lý
Giải pháp
Bổ sung deviceId
private String deviceId;

Mỗi thiết bị có một định danh riêng.

Ví dụ:

Phone  : a1b2c3
Laptop : x7y8z9
Tablet : p4q5r6