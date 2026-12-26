<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8"><meta name="viewport" content="width=device-width, initial-scale=1">
  <title>ParkEase | Smart Parking</title>
  <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/style.css">
</head>
<body>
<header class="topbar"><a class="brand" href="${pageContext.request.contextPath}/">ParkEase</a>
  <nav><a href="#slots">Parking slots</a><a href="#bookings">Bookings</a></nav></header>
<main>
  <section class="hero">
    <div><p class="eyebrow">SMART PARKING MANAGEMENT</p>
      <h1>Find a spot.<br><span>Park with ease.</span></h1>
      <p class="hero-copy">Check available spaces and reserve your parking slot in a few simple steps.</p>
      <a class="primary-link" href="#slots">Explore parking slots</a>
    </div>
    <div class="hero-art"><div class="road-line"></div><div class="parking-sign">P</div><div class="car">🚗</div><div class="hero-note">Simple · Fast · Convenient</div></div>
  </section>

  <c:if test="${not empty param.message}"><div class="notice success"><c:out value="${param.message}"/></div></c:if>
  <c:if test="${not empty param.error}"><div class="notice error"><c:out value="${param.error}"/></div></c:if>

  <section id="slots" class="section">
    <div class="section-heading"><div><p class="eyebrow">CHOOSE YOUR SPACE</p><h2>Parking availability</h2></div>
      <span class="small-label">Select an available slot to book</span></div>
    <div class="slot-grid">
      <c:forEach var="slot" items="${slots}">
        <article class="slot-card">
          <div class="slot-top"><span class="slot-icon">P</span>
            <span class="status ${slot.status == 'AVAILABLE' ? 'available' : 'occupied'}"><c:out value="${slot.status}"/></span></div>
          <h3><c:out value="${slot.slotNumber}"/></h3><p><c:out value="${slot.location}"/></p>
          <c:choose><c:when test="${slot.status == 'AVAILABLE'}">
            <form action="${pageContext.request.contextPath}/book" method="post" class="booking-form">
              <input type="hidden" name="slotId" value="${slot.id}">
              <label>Your name<input name="customerName" maxlength="80" required placeholder="Enter your name"></label>
              <label>Vehicle number<input name="vehicleNumber" maxlength="20" required placeholder="e.g. TS09AB1234"></label>
              <label>Start time<input type="datetime-local" name="startTime" required></label>
              <label>End time<input type="datetime-local" name="endTime" required></label>
              <button type="submit" class="book-button">Book this slot</button>
            </form>
          </c:when><c:otherwise><p class="unavailable-text">This slot is currently occupied.</p></c:otherwise></c:choose>
        </article>
      </c:forEach>
    </div>
  </section>

  <section id="bookings" class="section bookings-section">
    <div class="section-heading"><div><p class="eyebrow">RECENT ACTIVITY</p><h2>Booking records</h2></div></div>
    <div class="table-wrap"><table><thead><tr><th>Customer</th><th>Vehicle</th><th>Slot</th><th>Start</th><th>End</th><th>Status / Action</th></tr></thead>
      <tbody><c:forEach var="b" items="${bookings}"><tr>
        <td><c:out value="${b.customerName}"/></td><td><c:out value="${b.vehicleNumber}"/></td>
        <td><c:out value="${b.slotNumber}"/></td><td><c:out value="${b.startTime}"/></td>
        <td><c:out value="${b.endTime}"/></td><td><span class="status ${b.status == 'BOOKED' ? 'available' : 'occupied'}"><c:out value="${b.status}"/></span>
        <c:if test="${b.status == 'BOOKED'}"><form class="inline-form" action="${pageContext.request.contextPath}/cancel" method="post">
          <input type="hidden" name="bookingId" value="${b.id}"><button class="cancel-button" type="submit">Cancel</button></form></c:if></td>
      </tr></c:forEach>
      <c:if test="${empty bookings}"><tr><td colspan="6" class="empty">No bookings yet. Book your first parking slot above.</td></tr></c:if></tbody>
    </table></div>
  </section>
</main>
<footer>ParkEase · Smart Parking Management System · Student project demo</footer>
</body></html>
