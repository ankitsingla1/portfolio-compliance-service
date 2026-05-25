# High Level Design (HLD) - Portfolio Compliance Service

## Architecture
Layered Spring Boot service:

Client -> Controller -> Service -> Rule Engine -> Rule Factory -> Compliance Rules

## Design Patterns Used
1. Strategy Pattern
- `ComplianceRule` interface
- `MaxHoldingsRule`, `MaxSecurityWeightRule`, `RestrictedSecurityRule`
Purpose: encapsulates interchangeable rule algorithms.

2. Factory Pattern
- `RuleFactory`
Purpose: central creation/lookup of rules.

3. Dependency Injection (IoC)
- Spring `@Service`, `@Component`
Purpose: loose coupling.

4. Facade Pattern
- `ComplianceServiceImpl`
Purpose: single entry point to compliance processing.

5. Parallel Processing Pattern
- `ParallelRuleEngine`
Purpose: execute rule validations concurrently.

## Flow
1. API receives portfolio payload
2. Mapper converts DTO to domain
3. Service creates RuleContext
4. RuleEngine executes all rules
5. Violations aggregated
6. Response returned
