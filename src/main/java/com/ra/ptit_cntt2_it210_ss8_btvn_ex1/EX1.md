Lọt khoảng trắng vào Database:

Annotation @NotNull chỉ kiểm tra xem biến đó có bị null hay không. Nếu người dùng nhập khoảng trắng ("   "), nó vẫn được tính là một String có giá trị (không null).


Không chặn được request từ Postman (Lỗi 500):

Tại UserController, bạn thiếu annotation @Valid (hoặc @Validated) trước tham số @RequestBody AddressDto addressDto.