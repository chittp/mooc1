-- SQL Server schema for Perfume Store
CREATE TABLE users (
  id INT IDENTITY(1,1) PRIMARY KEY,
  username VARCHAR(50) NOT NULL UNIQUE,
  password_hash VARCHAR(100) NOT NULL,
  full_name NVARCHAR(100) NULL,
  email VARCHAR(100) NOT NULL UNIQUE,
  phone VARCHAR(20) NULL,
  role VARCHAR(10) NOT NULL DEFAULT 'USER',
  active BIT NOT NULL DEFAULT 1,
  created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
  updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME()
);

CREATE TABLE categories (
  id INT IDENTITY(1,1) PRIMARY KEY,
  name NVARCHAR(100) NOT NULL,
  slug VARCHAR(120) NOT NULL UNIQUE
);

CREATE TABLE products (
  id INT IDENTITY(1,1) PRIMARY KEY,
  name NVARCHAR(200) NOT NULL,
  description NVARCHAR(MAX) NULL,
  brand NVARCHAR(100) NULL,
  color NVARCHAR(50) NULL,
  price DECIMAL(18,2) NOT NULL,
  category_id INT NOT NULL,
  image_url NVARCHAR(500) NULL,
  stock INT NOT NULL DEFAULT 0,
  average_rating FLOAT NOT NULL DEFAULT 0,
  featured BIT NOT NULL DEFAULT 0,
  best_seller BIT NOT NULL DEFAULT 0,
  created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
  updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
  CONSTRAINT fk_products_category FOREIGN KEY (category_id) REFERENCES categories(id)
);

CREATE TABLE reviews (
  id INT IDENTITY(1,1) PRIMARY KEY,
  product_id INT NOT NULL,
  user_id INT NOT NULL,
  rating INT NOT NULL CHECK (rating BETWEEN 1 AND 5),
  comment NVARCHAR(1000) NULL,
  created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
  CONSTRAINT fk_reviews_product FOREIGN KEY (product_id) REFERENCES products(id),
  CONSTRAINT fk_reviews_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE orders (
  id INT IDENTITY(1,1) PRIMARY KEY,
  user_id INT NOT NULL,
  status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
  total_amount DECIMAL(18,2) NOT NULL DEFAULT 0,
  shipping_address NVARCHAR(300) NULL,
  payment_method VARCHAR(30) NULL,
  created_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
  updated_at DATETIME2 NOT NULL DEFAULT SYSUTCDATETIME(),
  CONSTRAINT fk_orders_user FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE order_items (
  order_id INT NOT NULL,
  product_id INT NOT NULL,
  quantity INT NOT NULL,
  price DECIMAL(18,2) NOT NULL,
  PRIMARY KEY (order_id, product_id),
  CONSTRAINT fk_items_order FOREIGN KEY (order_id) REFERENCES orders(id),
  CONSTRAINT fk_items_product FOREIGN KEY (product_id) REFERENCES products(id)
);

-- seed minimal data
INSERT INTO categories(name, slug) VALUES
(N'Nam', 'men'), (N'Nữ', 'women'), (N'Unisex', 'unisex');

INSERT INTO products(name, description, brand, color, price, category_id, stock, featured, best_seller)
VALUES (N'Classic Pour Homme', N'Hương gỗ cổ điển', N'BrandA', N'Nâu', 120.00, 1, 100, 1, 0),
(N'Fresh Blossom', N'Hoa tươi mát', N'BrandB', N'Hồng', 95.50, 2, 100, 0, 1),
(N'Urban Unisex', N'Phong cách hiện đại', N'BrandC', N'Xám', 150.00, 3, 50, 1, 1);

