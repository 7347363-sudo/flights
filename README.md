# Flights REST API — Лабораторна робота №6

Дисципліна: «Прикладна загальна теорія систем безпеки».
Тема: «Розробка веб-застосунку з використанням RESTful API».

Стек: Java 17, Spring Boot 3.5.7, Spring Web, Gradle (Groovy DSL).

## Запуск

```bash
./gradlew build      # Windows: gradlew.bat build
./gradlew bootRun    # Windows: gradlew.bat bootRun
```

Застосунок стартує на `http://localhost:8080`.

## Ендпоінти

| Метод  | URL             | Опис                         | Код відповіді |
|--------|-----------------|------------------------------|---------------|
| GET    | `/flights`      | Усі рейси                    | 200           |
| GET    | `/flights/{id}` | Рейс за id                   | 200 / 404     |
| POST   | `/flights`      | Створити рейс (JSON у body)  | 201 / 400     |
| DELETE | `/flights/{id}` | Видалити рейс                | 204 / 404     |

## Приклади curl

```bash
curl -i http://localhost:8080/flights
curl -i http://localhost:8080/flights/1
curl -i -X POST http://localhost:8080/flights \
  -H "Content-Type: application/json" \
  -d '{"flightNumber":"PS777","departure":"Odesa","arrival":"Vienna","departureDateTime":"2026-12-10T09:00:00","arrivalDateTime":"2026-12-10T11:30:00","price":150.00}'
curl -i -X DELETE http://localhost:8080/flights/2
```

Колекція Postman: `postman/Flights-Lab6.postman_collection.json`.
Запити для IntelliJ HTTP Client: `requests.http`.
