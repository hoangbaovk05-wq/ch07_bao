# ch07_bao

**Bao Music Store**

## Chạy với Tomcat 9.0

1. Giải nén ZIP rồi mở thư mục `ch07_bao` hoặc `pom.xml` trong IntelliJ. Chọn **Project SDK 17**.
2. ZIP có `target/ROOT.war` để chạy ngay. Sau khi sửa code, dùng JDK 17 và chạy `mvn clean package` hoặc chạy Maven **Lifecycle → package** trong IntelliJ để tạo lại WAR.
3. Triển khai WAR vào thư mục `webapps` của Tomcat 9.0. Dùng `ROOT.war` để mở tại [cổng mặc định 8080](http://localhost:8080/), hoặc đổi tên thành `ch07_bao.war` để mở tại [đường dẫn /ch07_bao/](http://localhost:8080/ch07_bao/). Nếu Tomcat đã có một trang ROOT, dùng tên `ch07_bao.war` để chạy bên cạnh.

Dự án dùng Servlet 4.0 (`javax.servlet`) và JSTL 1.2, tương thích với Tomcat 9.0. Danh mục nằm trong `src/main/web/WEB-INF/products.txt`.

## Đưa lên Render

Đưa nội dung thư mục `ch07_bao` lên repo GitHub riêng để `Dockerfile` và `pom.xml` nằm ở gốc repo. `target/` đã có trong `.gitignore`.

Tạo **New → Web Service → Git Provider**, chọn repo rồi chọn **Language: Docker**. Dùng nhánh chứa mã nguồn, giữ **Root Directory** và **Docker Command** trống, đặt **Dockerfile Path** là `./Dockerfile` và **Health Check Path** là `/`. Nếu muốn dùng Blueprint, repo đã có `render.yaml`.

Dockerfile build WAR bằng Java 17 và Maven rồi chạy bằng Tomcat 9.0. Tomcat nghe trên `0.0.0.0`, dùng `PORT` trên Render và mặc định `8080` ở máy local. [Tài liệu Render Docker](https://render.com/docs/docker)

## Giỏ hàng và nguồn tham khảo

`HttpSession` giữ giỏ phía server. Tomcat quản lý cookie `JSESSIONID` để chọn đúng phiên. Form POST dùng hidden fields cho thao tác và mã CD. Giá đến từ danh mục server, tính bằng `BigDecimal`. Sau khi thay đổi giỏ, HTTP 303 chuyển về trang giỏ để refresh không gửi lại POST.

Bố cục JSP và cách tổ chức `CartServlet`, `Cart`, `LineItem`, `Product` và `ProductIO` dựa trên [btc7](https://github.com/lh290806/btc7). Mã và giá CD đối chiếu với [repo tham khảo Chương 7](https://github.com/raphaelkzz/chapter07-shopping-cart).

## Kiểm thử

Build bằng JDK 17 và chạy WAR trên Tomcat 9.0.123. Đã kiểm tra danh mục, CSS, thêm lại CD, cập nhật, xóa, giỏ rỗng, số lượng và mã CD sai, hai phiên riêng, HTTP 303 và checkout. Hai CD `8601` và một CD `pf01` cho tổng `$42.85`. Docker Desktop chưa chạy nên Docker image và URL Render chưa được kiểm thử.
