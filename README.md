# Currency conversion API

This Spring Boot service converts an amount from one currency to another and records the result. Clients can also retrieve the history of single conversions. The conversion use case asks an HTTP rate provider for the rate and writes the conversion through the configured persistence adapter.

```mermaid
flowchart TD
    Client --> Controller["ExchangeController"]
    Controller --> Convert["Convert an amount"]
    Convert --> Rates["HTTP exchange-rate provider"]
    Convert --> Store["SQL or MongoDB adapter"]
    Controller --> History["List saved conversions"]
    History --> Store
```

The [controller](src/main/java/edu/itba/class10/api/controller/ExchangeController.java) implements the conversion and history endpoints. The [test suite](src/test/java/edu/itba/class10) covers the controller, conversion rules, and persistence.
