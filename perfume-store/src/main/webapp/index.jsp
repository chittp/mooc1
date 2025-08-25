<%@ page contentType="text/html; charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8" />
    <title>Perfume Store - Home</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 0; }
        header { background: #222; color: #fff; padding: 12px 20px; }
        nav a { color: #fff; margin-right: 12px; text-decoration: none; }
        .container { padding: 20px; }
    </style>
    <link rel="icon" href="data:,">
  </head>
  <body>
    <header>
        <nav>
            <a href="<%=request.getContextPath()%>/home">Trang chủ</a>
            <a href="#">Sản phẩm</a>
            <a href="#">Đăng nhập</a>
            <a href="#">Đăng ký</a>
        </nav>
    </header>
    <div class="container">
        <h2>Chào mừng đến với Perfume Store</h2>
        <p>Khởi tạo dự án thành công. Bắt đầu triển khai các chức năng...</p>
    </div>
  </body>
  </html>
