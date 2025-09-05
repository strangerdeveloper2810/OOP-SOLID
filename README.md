# 📖 Java OOP + Library Management Project - Tổng hợp Kiến Thức

## 1. ✨ Tình huống project

Xây dựng một ứng dụng console Java nhỏ gọn để:

* Quản lý danh sách sách (Book)
* Ôn tập OOP, SOLID, Java Collection
* Tự tay thiết kế theo clean code + clean architecture

---

## 2. 🔧 Chức năng app

* Thêm sách mới
* Hiển thị danh sách sách
* Tìm sách theo tên
* Xoá sách theo ID

---

## 3. 📊 Kiến thức đã ôn tập

### ✅ OOP Core

* **Class & Object**: `Book`, `BookService`, `ConsoleUI`
* **Encapsulation**: getter/setter cho field private
* **Polymorphism**: `BookService` chỉ gọi qua `BookRepository`
* **Abstraction**: interface `BookRepository` trình bày hành vi trẫn
* **Composition**: `BookService` có chứa `BookRepository`

### ✅ SOLID Principles

| Nguyên lý | Áp dụng                                                |
| --------- | ------------------------------------------------------ |
| S - SRP   | Mỗi class 1 vai trò duy nhất                           |
| O - OCP   | Thêm repo mới không động vào service                   |
| L - LSP   | `BookService` xài được mọi implement repo              |
| I - ISP   | Interface repo chiỉ có hành vi cần thiết               |
| D - DIP   | `BookService` phụ thuộc interface thay vì class cụ thể |

### ✅ Java Collection

* `ArrayList<Book>` trong `InMemoryBookRepository`
* Duyệt list khi in, tìm title, xóa theo ID

---

## 4. 📅 Mindset thiết kế đúng

* **DI (Dependency Injection)**: Truyền `BookRepository` từ ngoài vào `BookService`
* **DIP (Dependency Inversion)**: Phụ thuộc abstraction, không gán cứng class cụ thể
* **DRY (Don't Repeat Yourself)**: Logic dùng chung (đổi chiếu, log, validate) tách riêng
* **Interface vs Abstract**:

    * Interface: Cho nhiều class không liên quan cùng implement 1 hành vi
    * Abstract: Cho các class cùng bản chất chia sẻ logic chung

---

## 5. ⚠️ Lỗi tư duy hay gặp

* ✖ BookService tự khởi tạo InMemoryBookRepository (vi phạm DIP)
* ✖ In logic (System.out.println) trong service thay vì trong UI
* ✖ Interface chứa quá nhiều method (vi phạm ISP)
* ✖ Truyền tham số trùng lặp, code không tái sử dụng (vi phạm DRY)

---

## 6. 🚀 Gợi ý phát triển thêm

* ❌ Validate logic (trùng ID, tên trống...)
* 📃 Lưu và đọc sách từ file (FileBookRepository)
* 🏢 Dùng DB thật (MySQL, JDBC, Spring Data JPA)
* 🌐 Chuyển sang WebApp (Spring Boot)

---

## 7. ⚡ Tips nhớ lâu

> "Class phụ thuộc Interface, Interface định nghĩa hành vi.
> Logic dùng chung để abstract. In ra giao diện thì về UI."
