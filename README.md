# 📚 WEBSITE-LIBRARY

> **Hệ thống quản lý thư viện được xây dựng với Java Servlet, JSP và MySQL**

WEBSITE-LIBRARY là một ứng dụng web quản lý thư viện được xây dựng bằng **Java Servlet và JSP**, sử dụng **MySQL Server** để lưu trữ dữ liệu.

Dự án mô phỏng các nghiệp vụ cơ bản của một hệ thống thư viện, bao gồm **đăng nhập, quản lý sách, quản lý thông tin mượn sách, kiểm tra dữ liệu đầu vào và xử lý ngày mượn/trả**.

Mục tiêu của project là thực hành việc xây dựng một ứng dụng Java Web có kết nối cơ sở dữ liệu và xử lý các nghiệp vụ ở phía server.

---

## 🎯 Mục tiêu dự án

WEBSITE-LIBRARY được xây dựng nhằm thực hành:

* Java Servlet
* JSP
* HTTP Request / Response
* Session Management
* Server-side Validation
* MySQL Database
* JDBC
* CRUD Operations
* Xử lý dữ liệu từ Form
* Xử lý ngày tháng
* Điều hướng bằng Forward / Redirect
* Tổ chức Controller và View

---

# ✨ Tính năng

## 🔐 Đăng nhập / Đăng xuất

Hệ thống hỗ trợ người dùng đăng nhập và đăng xuất.

Sau khi đăng nhập thành công, thông tin phiên làm việc được lưu bằng `HttpSession`.

```text
User
 │
 ▼
Login Form
 │
 ▼
LoginServlet
 │
 ▼
Validate User
 │
 ▼
Create Session
 │
 ▼
Library System
```

Người dùng chưa đăng nhập sẽ không được phép truy cập các chức năng yêu cầu xác thực.

---

## 📚 Quản lý sách

Hệ thống hỗ trợ các nghiệp vụ cơ bản liên quan đến sách.

Các thông tin sách được lưu trữ trong **MySQL Database**.

Các thao tác chính gồm:

* Hiển thị danh sách sách
* Thêm dữ liệu sách
* Xử lý thông tin sách
* Xóa sách
* Cập nhật trạng thái/dữ liệu liên quan

Dữ liệu được truy xuất thông qua tầng xử lý phía server.

---

## 👤 Quản lý người dùng

Hệ thống xử lý thông tin người dùng phục vụ cho quá trình sử dụng thư viện.

Các thông tin người dùng được sử dụng trong quá trình:

* Đăng nhập
* Quản lý phiên
* Đăng ký mượn sách
* Xử lý các nghiệp vụ thư viện

---

## 📖 Quản lý mượn sách

Người dùng có thể thực hiện quy trình đăng ký mượn sách.

Luồng xử lý:

```text
Chọn sách
   │
   ▼
Nhập thông tin mượn
   │
   ▼
Validation
   │
   ▼
Xử lý nghiệp vụ
   │
   ▼
Lưu dữ liệu
   │
   ▼
MySQL
```

Thông tin liên quan đến quá trình mượn được xử lý ở phía server và lưu trữ trong database.

---

## 📅 Xử lý ngày mượn / ngày trả

Ứng dụng sử dụng Java Date/Time API để xử lý ngày tháng.

Một số nghiệp vụ liên quan đến:

* Ngày mượn
* Thời gian mượn
* Ngày trả
* Tính toán thời hạn

được xử lý tại server trước khi hiển thị kết quả cho người dùng.

---

## ✅ Server-side Validation

Dữ liệu từ form được kiểm tra ở phía server trước khi thực hiện nghiệp vụ.

Các trường hợp dữ liệu không hợp lệ được xử lý và trả về giao diện để người dùng sửa lại.

```text
Client
  │
  ▼
Form Data
  │
  ▼
Servlet
  │
  ▼
Validation
  │
  ├── Invalid ──► Error Message
  │
  └── Valid ────► Business Logic
                       │
                       ▼
                    MySQL
```

---

# 🗄️ Database

WEBSITE-LIBRARY sử dụng **MySQL Server** làm hệ quản trị cơ sở dữ liệu.

Database chịu trách nhiệm lưu trữ dữ liệu thay vì phụ thuộc hoàn toàn vào session hoặc dữ liệu tĩnh.

```text
Java Servlet
      │
      │ JDBC
      ▼
MySQL Server
      │
      ├── User Data
      ├── Book Data
      └── Borrowing Data
```

Việc sử dụng database giúp dữ liệu có tính **persistent**, cho phép dữ liệu vẫn tồn tại sau khi session hoặc ứng dụng được khởi động lại.

---

# 🏗️ Kiến trúc hệ thống

Ứng dụng được xây dựng theo mô hình Web Application với Servlet/JSP và Database.

```text
┌───────────────────────────┐
│          Browser          │
│                           │
│       HTML / JSP          │
└─────────────┬─────────────┘
              │
              │ HTTP
              ▼
┌───────────────────────────┐
│       Java Web Layer      │
│                           │
│       Servlet             │
│       Controller          │
└─────────────┬─────────────┘
              │
              │ JDBC
              ▼
┌───────────────────────────┐
│       MySQL Server        │
│                           │
│       Database            │
└───────────────────────────┘
```

---

# 📂 Cấu trúc dự án

```text
WEBSITE-LIBRARY/
│
├── src/
│   └── main/
│       │
│       ├── java/
│       │   └── controller/
│       │       ├── BookItem.java
│       │       ├── LoginServlet.java
│       │       ├── LogoutServlet.java
│       │       ├── DeleteBookServlet.java
│       │       ├── RedirectServlet.java
│       │       └── ValidationServlet.java
│       │
│       └── webapp/
│           ├── login.jsp
│           ├── index.jsp
│           ├── danhsach.jsp
│           ├── xacnhan.jsp
│           ├── hello.jsp
│           │
│           └── WEB-INF/
│               └── Emails.txt
│
└── README.md
```

---

# 🔄 Luồng xử lý

Một luồng nghiệp vụ cơ bản của hệ thống:

```text
                ┌─────────────┐
                │    User     │
                └──────┬──────┘
                       │
                       ▼
                ┌─────────────┐
                │ Login Page  │
                └──────┬──────┘
                       │
                       ▼
                ┌─────────────┐
                │   Servlet   │
                └──────┬──────┘
                       │
                       ▼
                ┌─────────────┐
                │ Validation  │
                └──────┬──────┘
                       │
                       ▼
                ┌─────────────┐
                │   Business  │
                │    Logic    │
                └──────┬──────┘
                       │
                       ▼
                ┌─────────────┐
                │    MySQL    │
                └──────┬──────┘
                       │
                       ▼
                ┌─────────────┐
                │     JSP     │
                └─────────────┘
```

---

# 🛠️ Công nghệ sử dụng

## Backend

* **Java**
* **Java Servlet**
* **JSP**
* **JDBC**

## Database

* **MySQL Server**

## Frontend

* **JSP**
* **HTML**
* **CSS**
* **JavaScript**

## Java APIs

* `HttpServlet`
* `HttpSession`
* `RequestDispatcher`
* `LocalDate`
* `DateTimeFormatter`
* Java Collections
* Java I/O

## Development Tools

* Git
* GitHub
* Java IDE
* MySQL Server

---

# 🔐 Authentication & Session

Hệ thống sử dụng `HttpSession` để duy trì trạng thái đăng nhập của người dùng.

Luồng xác thực:

```text
Login
  │
  ▼
Validate credentials
  │
  ▼
Create HttpSession
  │
  ▼
Authenticated User
  │
  ├── Access Library
  ├── Borrow Books
  └── Manage Session
```

Session được sử dụng để xác định trạng thái người dùng trong các request tiếp theo.

---

# ⚠️ Security

Phiên bản hiện tại **đã có các chức năng nền tảng của hệ thống**, tuy nhiên phần security vẫn còn có thể cải thiện.

Các vấn đề cần tiếp tục xử lý:

* [ ] Password hashing
* [ ] Không hard-code credentials
* [ ] Đưa database credentials ra environment variables
* [ ] PreparedStatement cho toàn bộ database query
* [ ] Input sanitization
* [ ] CSRF protection
* [ ] Session fixation protection
* [ ] Session timeout
* [ ] Role-based authorization
* [ ] Kiểm soát quyền truy cập từng chức năng
* [ ] HTTPS khi deployment
* [ ] Secure cookie configuration

> Các mục trên là **định hướng hardening**, không có nghĩa hệ thống hiện tại không có authentication hoặc database.

---

# 🚀 Cài đặt

## 1. Clone repository

```bash
git clone https://github.com/KhangDo25/WEBSITE-LIBRARY.git
```

```bash
cd WEBSITE-LIBRARY
```

## 2. Cấu hình MySQL

Tạo MySQL database tương ứng với project.

```sql
CREATE DATABASE library;
```

Sau đó cấu hình:

```text
Database Host
Database Port
Database Name
Username
Password
```

theo môi trường local của bạn.

> Không commit password hoặc thông tin database production vào repository.

---

## 3. Cấu hình Java Web Server

Deploy project lên Java Servlet container tương thích với project.

Ví dụ:

* Apache Tomcat

Sau đó cấu hình application server trong IDE.

---

## 4. Chạy ứng dụng

Khởi động MySQL Server.

Sau đó:

```text
MySQL
   ↓
Java Web Server
   ↓
WEBSITE-LIBRARY
   ↓
Browser
```

Mở URL của application server để truy cập ứng dụng.

---

# 📸 Screenshots

Screenshots của hệ thống có thể được bổ sung tại:

```text
screenshots/
├── login.png
├── home.png
├── books.png
├── borrow.png
└── confirmation.png
```

Ví dụ:

```md
![Login](./screenshots/login.png)

![Library](./screenshots/books.png)

![Borrow Book](./screenshots/borrow.png)
```

---

# 🧠 Những gì học được

Thông qua project, các kiến thức chính được thực hành:

### Java Web

* Servlet lifecycle
* HTTP GET / POST
* Request Parameter
* Request Attribute
* Session
* Forward
* Redirect
* JSP

### Database

* MySQL
* JDBC
* Database connection
* CRUD
* Persistent data

### Application Logic

* Form processing
* Server-side validation
* Date calculation
* Session-based state
* Error handling

### Software Engineering

* Phân tách Controller / View
* Quản lý source code với Git
* Kết nối Web Application với Database
* Thiết kế flow cho một nghiệp vụ thực tế

---

# 🔮 Định hướng phát triển

### Security

* [ ] Password hashing
* [ ] Environment configuration
* [ ] Prepared statements
* [ ] CSRF protection
* [ ] RBAC
* [ ] Session hardening

### Backend

* [ ] Service layer
* [ ] DAO / Repository layer
* [ ] Centralized exception handling
* [ ] Logging
* [ ] API layer

### Library

* [ ] Quản lý sách
* [ ] Quản lý độc giả
* [ ] Quản lý phiếu mượn
* [ ] Quản lý trả sách
* [ ] Theo dõi sách quá hạn
* [ ] Tính phí phạt
* [ ] Tìm kiếm và lọc sách
* [ ] Thống kê hoạt động thư viện

### Testing & Deployment

* [ ] Unit Testing
* [ ] Integration Testing
* [ ] Docker
* [ ] CI/CD
* [ ] Production Deployment

---

# 📊 Trạng thái dự án

| Thành phần             | Trạng thái |
| ---------------------- | ---------- |
| Java Servlet           | ✅          |
| JSP                    | ✅          |
| MySQL Server           | ✅          |
| JDBC                   | ✅          |
| Database Persistence   | ✅          |
| Login / Logout         | ✅          |
| Session Management     | ✅          |
| Form Processing        | ✅          |
| Server-side Validation | ✅          |
| Book Management        | ✅          |
| Borrowing Flow         | ✅          |
| CRUD Operations        | ✅          |
| Security Hardening     | 🔄         |
| Automated Testing      | ⏳          |
| CI/CD                  | ⏳          |
| Production Deployment  | ⏳          |

**Trạng thái:** `Functional / Educational Project`

---

# 👨‍💻 Tác giả

**Khang Do**

Sinh viên Công nghệ thông tin

GitHub: [@KhangDo25](https://github.com/KhangDo25)

---

# 📄 License

Dự án được xây dựng nhằm mục đích **học tập, thực hành Java Web và xây dựng portfolio cá nhân**.
