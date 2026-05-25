# Portfolio Compliance Validation Service

## Features

- SOLID compliant architecture
- Strategy Pattern for rules
- Composite orchestration via RuleEngine
- Factory Pattern for rule resolution
- Immutable domain models using Java Records
- Shared RuleContext
- Config-driven rules
- Parallel rule execution
- Global exception handling
- Validation support
- Fully extensible design

## Run

```bash
mvn spring-boot:run
```

## API

POST

http://localhost:8080/api/v1/compliance/validate

## Sample Request

```json
{
  "portfolioId": "PF-101",
  "holdings": [
    {
      "securityId": "AAPL",
      "quantity": 100,
      "price": 200
    },
    {
      "securityId": "XYZ",
      "quantity": 10,
      "price": 100
    }
  ]
}
```