🔗 Java URL Shortener (Spring Boot)

A working URL Shortener web application built using Java Spring Boot for the backend and a static frontend (HTML, CSS, JavaScript).
It converts long URLs into short, shareable links and redirects users to the original destination.

✨ Features

🚀 Create short URLs from long links
🛠 Optional custom short code support
🔁 Redirect short URL to the original URL
📜 Recent links list display
📊 Click count tracking
📦 Long URLs wrap inside the card properly
🔗 Preloaded working short URL:

http://localhost:8080/google
📦 Requirements

Make sure the following are installed:

☕ Java 17+
📦 Apache Maven

▶️ Run the Project

Start the Spring Boot application:

mvn spring-boot:run

Then open in your browser:

http://localhost:8080
🗄 H2 Database Console

You can inspect stored URL data using the H2 database console.

Open:

http://localhost:8080/h2-console

Use the following JDBC configuration:

JDBC URL: jdbc:h2:file:./data/urlshortenerdb
Username: sa
Password: (leave blank)
📂 Project Structure
src
 ├── controller   → 🌐 REST APIs + redirect endpoints
 ├── service      → ⚙ Business logic
 ├── repository   → 🗄 Database access layer
 ├── model        → 📦 JPA entity classes
 └── static       → 🎨 Frontend (HTML / CSS / JS)
🧠 System Design Concepts Demonstrated

⚡ URL mapping and redirection
📡 REST API communication
🗄 Database persistence using JPA
📊 Basic analytics (click tracking)
🏗 Backend + frontend integration
