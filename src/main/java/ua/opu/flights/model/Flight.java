package ua.opu.flights.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Авіарейс.
 * Поля відповідають завданню: id, departure, arrival, departureDateTime,
 * arrivalDateTime, price, flight_number (flightNumber), creation_date (creationDate).
 * У Java прийнято camelCase, тому flight_number -> flightNumber, creation_date -> creationDate.
 */
public class Flight {

    private Long id;
    private String flightNumber;
    private String departure;
    private String arrival;
    private LocalDateTime departureDateTime;
    private LocalDateTime arrivalDateTime;
    private BigDecimal price;
    private LocalDateTime creationDate;

    /** Порожній конструктор потрібен бібліотеці Jackson для перетворення JSON -> об'єкт. */
    public Flight() {
    }

    public Flight(Long id, String flightNumber, String departure, String arrival,
                  LocalDateTime departureDateTime, LocalDateTime arrivalDateTime,
                  BigDecimal price, LocalDateTime creationDate) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.departure = departure;
        this.arrival = arrival;
        this.departureDateTime = departureDateTime;
        this.arrivalDateTime = arrivalDateTime;
        this.price = price;
        this.creationDate = creationDate;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getArrival() {
        return arrival;
    }

    public void setArrival(String arrival) {
        this.arrival = arrival;
    }

    public LocalDateTime getDepartureDateTime() {
        return departureDateTime;
    }

    public void setDepartureDateTime(LocalDateTime departureDateTime) {
        this.departureDateTime = departureDateTime;
    }

    public LocalDateTime getArrivalDateTime() {
        return arrivalDateTime;
    }

    public void setArrivalDateTime(LocalDateTime arrivalDateTime) {
        this.arrivalDateTime = arrivalDateTime;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    @Override
    public String toString() {
        return "Flight{id=" + id + ", flightNumber='" + flightNumber + "', departure='" + departure
                + "', arrival='" + arrival + "', departureDateTime=" + departureDateTime
                + ", arrivalDateTime=" + arrivalDateTime + ", price=" + price
                + ", creationDate=" + creationDate + '}';
    }
}
