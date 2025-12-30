# Online Shopping API

A comprehensive RESTful API for an e-commerce/online shopping platform built with Spring Boot, featuring product management, shopping cart, orders, payments, and user management.

## 🚀 Features

- **Product Management**: Create, read, update, and delete products with categories
- **Shopping Cart**: Add items to cart, update quantities, and manage cart items
- **Order Management**: Place orders, track order status, and manage order items
- **User Management**: User registration, authentication, and profile management
- **Payment Processing**: Handle payment transactions and payment methods
- **Wishlist**: Save products for later purchase
- **Shipping Address**: Manage multiple shipping addresses
- **Reviews & Ratings**: Customer reviews and product ratings
- **File Upload**: Support for image and PDF file uploads
- **Exception Handling**: Global exception handling for consistent error responses

## 🛠️ Technology Stack

- **Java 17**: Core programming language
- **Spring Boot 3.4.4**: Main framework
  - Spring Web: RESTful API development
  - Spring Data JPA: Database access and ORM
  - MyBatis 3.0.4**: Alternative SQL mapping
- **Gradle**: Build automation tool
- **Lombok**: Reduce boilerplate code
- **MapStruct 1.4.2**: Object mapping
- **JUnit 5**: Testing framework
- **Database**: (Configure your preferred database)

## 📋 Prerequisites

- Java Development Kit (JDK) 17 or higher
- Gradle (or use included Gradle wrapper)
- Your preferred database (PostgreSQL, MySQL, etc.)
- IDE (IntelliJ IDEA, Eclipse, VS Code, etc.)

## 🔧 Installation & Setup

### 1. Clone the repository

```bash
git clone <repository-url>
cd online-shopping
```

### 2. Configure Database

Update `src/main/resources/application.properties` with your database configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/online_shopping
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

### 3. Build the project

```bash
# Windows
gradlew.bat clean build

# Linux/Mac
./gradlew clean build
```

### 4. Run the application

```bash
# Windows
gradlew.bat bootRun

# Linux/Mac
./gradlew bootRun
```

The API will be available at `http://localhost:8080`

## 📁 Project Structure

```
online-shopping/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── az/
│   │   │       └── eshop/
│   │   │           ├── controller/      # REST Controllers
│   │   │           ├── service/         # Business Logic
│   │   │           ├── repository/      # Data Access Layer
│   │   │           ├── model/           # Entity Models
│   │   │           ├── dto/             # Data Transfer Objects
│   │   │           ├── mapper/          # MapStruct & MyBatis Mappers
│   │   │           └── exception/       # Exception Handlers
│   │   └── resources/
│   │       ├── application.properties   # Configuration
│   │       └── mybatis/mappers/         # MyBatis XML Mappers
│   └── test/                            # Unit & Integration Tests
├── build.gradle                         # Gradle build configuration
├── settings.gradle                      # Gradle settings
└── README.md                            # This file
```

## 🔌 API Endpoints

### Products
- `GET /api/product` - Get all products
- `GET /api/product/{id}` - Get product by ID
- `POST /api/product` - Create new product
- `PUT /api/product/{id}` - Update product
- `DELETE /api/product/{id}` - Delete product

### Categories
- `GET /api/category` - Get all categories
- `GET /api/category/{id}` - Get category by ID
- `POST /api/category` - Create new category
- `PUT /api/category/{id}` - Update category
- `DELETE /api/category/{id}` - Delete category

### Cart
- `GET /api/cart` - Get all carts
- `GET /api/cart/{id}` - Get cart by ID
- `POST /api/cart` - Create new cart
- `PUT /api/cart/{id}` - Update cart
- `DELETE /api/cart/{id}` - Delete cart

### Cart Items
- `GET /api/cartitem` - Get all cart items
- `GET /api/cartitem/{id}` - Get cart item by ID
- `POST /api/cartitem` - Add item to cart
- `PUT /api/cartitem/{id}` - Update cart item
- `DELETE /api/cartitem/{id}` - Remove item from cart

### Orders
- `GET /api/order` - Get all orders
- `GET /api/order/{id}` - Get order by ID
- `POST /api/order` - Create new order
- `PUT /api/order/{id}` - Update order
- `DELETE /api/order/{id}` - Delete order

### Order Items
- `GET /api/orderitem` - Get all order items
- `GET /api/orderitem/{id}` - Get order item by ID
- `POST /api/orderitem` - Create order item
- `PUT /api/orderitem/{id}` - Update order item
- `DELETE /api/orderitem/{id}` - Delete order item

### Users
- `GET /api/user` - Get all users
- `GET /api/user/{id}` - Get user by ID
- `POST /api/user` - Create new user
- `PUT /api/user/{id}` - Update user
- `DELETE /api/user/{id}` - Delete user

### Payments
- `GET /api/payment` - Get all payments
- `GET /api/payment/{id}` - Get payment by ID
- `POST /api/payment` - Process payment
- `PUT /api/payment/{id}` - Update payment
- `DELETE /api/payment/{id}` - Delete payment

### Shipping Addresses
- `GET /api/shippingaddress` - Get all shipping addresses
- `GET /api/shippingaddress/{id}` - Get shipping address by ID
- `POST /api/shippingaddress` - Create new shipping address
- `PUT /api/shippingaddress/{id}` - Update shipping address
- `DELETE /api/shippingaddress/{id}` - Delete shipping address

### Reviews
- `GET /api/review` - Get all reviews
- `GET /api/review/{id}` - Get review by ID
- `POST /api/review` - Create new review
- `PUT /api/review/{id}` - Update review
- `DELETE /api/review/{id}` - Delete review

### Wishlist
- `GET /api/wishlist` - Get all wishlists
- `GET /api/wishlist/{id}` - Get wishlist by ID
- `POST /api/wishlist` - Create new wishlist
- `PUT /api/wishlist/{id}` - Update wishlist
- `DELETE /api/wishlist/{id}` - Delete wishlist

### Accounts
- `GET /api/account` - Get all accounts
- `GET /api/account/{id}` - Get account by ID
- `POST /api/account` - Create new account
- `PUT /api/account/{id}` - Update account
- `DELETE /api/account/{id}` - Delete account

### Roles
- `GET /api/role` - Get all roles
- `GET /api/role/{id}` - Get role by ID
- `POST /api/role` - Create new role
- `PUT /api/role/{id}` - Update role
- `DELETE /api/role/{id}` - Delete role

### User Roles
- `GET /api/userrole` - Get all user roles
- `GET /api/userrole/{id}` - Get user role by ID
- `POST /api/userrole` - Assign role to user
- `PUT /api/userrole/{id}` - Update user role
- `DELETE /api/userrole/{id}` - Remove user role

### File Upload
- `POST /api/v1/files/image` - Upload image
- `GET /api/v1/files/image/{id}` - Download image
- `POST /api/v1/files/image/base64` - Upload base64 images
- `POST /api/v1/files/pdf` - Upload PDF
- `GET /api/v1/files/pdf/{id}` - Download PDF
- `GET /api/v1/files/pdf` - Get all PDFs (paginated)

## 🧪 Testing

Run the tests with:

```bash
# Windows
gradlew.bat test

# Linux/Mac
./gradlew test
```

## 📦 Building for Production

Create a production-ready JAR file:

```bash
# Windows
gradlew.bat build -x test

# Linux/Mac
./gradlew build -x test
```

The JAR file will be created in `build/libs/online-shopping-0.0.1-SNAPSHOT.jar`

Run the JAR:

```bash
java -jar build/libs/online-shopping-0.0.1-SNAPSHOT.jar
```

## 🔐 Security Considerations

⚠️ **Important**: This is a basic implementation. For production use, consider adding:

- Spring Security for authentication and authorization
- JWT tokens for stateless authentication
- Password encryption (BCrypt)
- Input validation
- Rate limiting
- CORS configuration
- HTTPS/TLS
- API versioning
- Request logging and monitoring

## 📝 Development Notes

- All entities use JPA annotations for ORM
- MapStruct is used for DTO-Entity mapping
- MyBatis is available for complex SQL queries (Role and UserRole)
- Lombok reduces boilerplate code (getters, setters, builders)
- Global exception handling ensures consistent error responses

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License - see the LICENSE file for details.

## 👥 Authors

- Your Name - Initial work

## 🙏 Acknowledgments

- Spring Boot team for the excellent framework
- All contributors and maintainers

## 📞 Support

For support, email your-email@example.com or open an issue in the repository.

---

**Note**: Remember to update the database configuration, add proper authentication/authorization, and implement security best practices before deploying to production.
# Gradle
.gradle/
build/
!gradle/wrapper/gradle-wrapper.jar
!**/src/main/**/build/
!**/src/test/**/build/

# IDE - IntelliJ IDEA
.idea/
*.iws
*.iml
*.ipr
out/
!**/src/main/**/out/
!**/src/test/**/out/

# IDE - Eclipse
.apt_generated
.classpath
.factorypath
.project
.settings
.springBeans
.sts4-cache
bin/
!**/src/main/**/bin/
!**/src/test/**/bin/

# IDE - NetBeans
/nbproject/private/
/nbbuild/
/dist/
/nbdist/
/.nb-gradle/

# IDE - VS Code
.vscode/

# Compiled class files
*.class

# Log files
*.log

# Package Files
*.jar
*.war
*.nar
*.ear
*.zip
*.tar.gz
*.rar

# Virtual machine crash logs
hs_err_pid*
replay_pid*

# OS specific files
.DS_Store
.DS_Store?
._*
.Spotlight-V100
.Trashes
ehthumbs.db
Thumbs.db

# Application specific
/uploads/
/temp/
/logs/

# Environment variables
.env
.env.local
.env.*.local

# Database
*.db
*.sqlite
*.sqlite3

# Maven (if switching to Maven)
target/
pom.xml.tag
pom.xml.releaseBackup
pom.xml.versionsBackup
pom.xml.next
release.properties
dependency-reduced-pom.xml
buildNumber.properties
.mvn/timing.properties
.mvn/wrapper/maven-wrapper.jar

# Node (if using frontend)
node_modules/
npm-debug.log*
yarn-debug.log*
yarn-error.log*

# Generated files
generated/
*.swp
*.swo
*~

