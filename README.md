# ParkEase — Smart Parking Management System

A beginner-friendly Java web application using Java Servlets/JSP, HTML, CSS, JDBC and MySQL.

## Features
- View parking slots and their current availability.
- Book an available slot with name, vehicle number and time range.
- View booking records.
- Cancel an active booking and release its slot.
- Uses prepared statements and a database transaction when booking.

## Requirements
- JDK 17
- Apache Maven
- MySQL Server 8.x
- Apache Tomcat 10.1
- IDE such as IntelliJ IDEA, Eclipse or VS Code with Java extensions

## 1. Create the database
1. Open MySQL Workbench or your MySQL client.
2. Run the complete script in `database/schema.sql`.
3. It creates `smart_parking`, the two tables and six sample slots.

## 2. Configure database access
The app reads these environment variables:
- `DB_URL` (default: `jdbc:mysql://localhost:3306/smart_parking?useSSL=false&serverTimezone=UTC`)
- `DB_USER` (default: `root`)
- `DB_PASSWORD` (default: empty)

Set `DB_PASSWORD` to your own MySQL password. Do not put real passwords in source code or upload them to GitHub.

## 3. Build and run
From the folder containing `pom.xml`, run:
```bash
mvn clean package
```
Copy `target/smart-parking.war` into Tomcat 10.1's `webapps` folder and start Tomcat.
Open:
`http://localhost:8080/smart-parking/`

Alternatively, import the folder as a Maven project in your IDE and deploy it to Tomcat 10.1.

## How the application works
1. `HomeServlet` receives GET `/`, asks `ParkingDAO` for slots and booking records, then forwards them to `index.jsp`.
2. `index.jsp` displays the slot cards and booking table. The form sends a POST request to `/book`.
3. `BookServlet` validates the form values and calls `ParkingDAO.bookSlot()`.
4. `ParkingDAO` uses JDBC to connect to MySQL. It checks and locks the selected slot, inserts the booking and marks the slot OCCUPIED in one transaction.
5. `/cancel` cancels a booking and makes its slot AVAILABLE again.

## Important project limitations
This is a learning/demo project, not a production parking platform:
- There is no user authentication or admin login yet.
- The demo marks a slot occupied for one booking at a time; it does not yet calculate overlapping time ranges.
- Anyone who can access this demo can see booking records and cancel bookings. Add authentication and authorization before real deployment.
- It does not use physical sensors or detect cars automatically. Availability is managed in the database.

## Interview explanation
"I developed a web-based Smart Parking Management System. I used HTML and CSS to create the user interface, Java Servlets and JSP for backend request handling and page rendering, JDBC to connect the Java application to MySQL, and MySQL to store parking slots and booking details. Users can view available slots, book a slot, view bookings and cancel a booking. When a booking is confirmed, the backend updates the slot status in the database."

Only describe the parts you have personally run, tested and understood.
