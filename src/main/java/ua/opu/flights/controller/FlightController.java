package ua.opu.flights.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import ua.opu.flights.model.Flight;

import java.math.BigDecimal;
import java.net.URI;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;

/**
 * REST-контролер для управління авіарейсами.
 * Для спрощення вся логіка знаходиться в контролері,
 * а статичний список flights емулює базу даних.
 */
@RestController
@RequestMapping("/flights")
public class FlightController {

    /** Лічильник для генерації id нових рейсів. */
    private static final AtomicLong ID_SEQUENCE = new AtomicLong(0);

    /**
     * "База даних" рейсів. Список змінюваний (на відміну від List.of у прикладі),
     * бо POST і DELETE мають додавати/видаляти елементи.
     * CopyOnWriteArrayList - потокобезпечний, бо запити обробляються в різних потоках.
     */
    private static final List<Flight> flights = new CopyOnWriteArrayList<>(List.of(
            new Flight(ID_SEQUENCE.incrementAndGet(), "PS101", "Kyiv", "Warsaw",
                    LocalDateTime.of(2026, 12, 1, 8, 30), LocalDateTime.of(2026, 12, 1, 10, 0),
                    new BigDecimal("120.00"), LocalDateTime.now()),
            new Flight(ID_SEQUENCE.incrementAndGet(), "LO752", "Warsaw", "London",
                    LocalDateTime.of(2026, 12, 2, 13, 15), LocalDateTime.of(2026, 12, 2, 15, 5),
                    new BigDecimal("185.50"), LocalDateTime.now()),
            new Flight(ID_SEQUENCE.incrementAndGet(), "AF1145", "Paris", "Budapest",
                    LocalDateTime.of(2026, 12, 3, 18, 40), LocalDateTime.of(2026, 12, 3, 21, 0),
                    new BigDecimal("99.99"), LocalDateTime.now())
    ));

    /** GET /flights - список усіх рейсів, 200 OK. */
    @GetMapping
    public ResponseEntity<List<Flight>> getAllFlights() {
        return ResponseEntity.ok(new ArrayList<>(flights));
    }

    /** GET /flights/{id} - рейс за id, 200 OK або 404 Not Found. */
    @GetMapping("/{id}")
    public ResponseEntity<Flight> getFlight(@PathVariable long id) {
        return findFlight(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * POST /flights - створення рейсу з даних у тілі запиту (JSON).
     * id та creationDate призначає сервер. Відповідь: створений рейс, 201 Created
     * + заголовок Location з адресою нового ресурсу.
     */
    @PostMapping
    public ResponseEntity<Flight> createFlight(@RequestBody Flight request) {
        if (isBlank(request.getFlightNumber()) || isBlank(request.getDeparture())
                || isBlank(request.getArrival())) {
            return ResponseEntity.badRequest().build();
        }

        request.setId(ID_SEQUENCE.incrementAndGet());
        request.setCreationDate(LocalDateTime.now());
        flights.add(request);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(request.getId())
                .toUri();
        return ResponseEntity.created(location).body(request);
    }

    /** DELETE /flights/{id} - видалення рейсу, 204 No Content або 404 Not Found. */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFlight(@PathVariable long id) {
        boolean removed = flights.removeIf(flight -> flight.getId() == id);
        return removed
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    private Optional<Flight> findFlight(long id) {
        return flights.stream()
                .filter(flight -> flight.getId() == id)
                .findFirst();
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
