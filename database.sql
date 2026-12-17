CREATE DATABASE nikon_lenses_db;
GO

USE nikon_lenses_db;
GO

CREATE TABLE lenses (
    id INT PRIMARY KEY,
    model NVARCHAR(100) NOT NULL,
    mount NVARCHAR(10) NOT NULL,
    lens_type NVARCHAR(20) NOT NULL,
    price FLOAT NOT NULL,
    qty INT NOT NULL CHECK (qty >= 0),
    status AS (CASE WHEN qty = 0 THEN N'Изчерпан' ELSE N'В наличност' END)
);
GO

INSERT INTO lenses (id, model, mount, lens_type, price, qty) VALUES
(1, N'NIKKOR Z 50mm f/1.8 S', N'Z', N'Прайм', 1199.00, 5),
(2, N'NIKKOR Z 24-70mm f/2.8 S', N'Z', N'Варио', 4499.00, 2),
(3, N'NIKKOR Z 85mm f/1.8 S', N'Z', N'Прайм', 1599.00, 0),
(4, N'NIKKOR Z 70-200mm f/2.8 VR S', N'Z', N'Варио', 5199.00, 1),
(5, N'AF-S NIKKOR 50mm f/1.8G', N'F', N'Прайм', 429.00, 8),
(6, N'AF-S NIKKOR 24-70mm f/2.8E ED VR', N'F', N'Варио', 3899.00, 2),
(7, N'AF-S NIKKOR 70-200mm f/2.8E FL ED VR', N'F', N'Варио', 4299.00, 3);
GO

SELECT * FROM lenses;
