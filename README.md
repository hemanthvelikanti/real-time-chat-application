# Loan Approval Workflow System

Spring Boot backend for the loan approval workflow described in `loan_approval_workflow_detailed.pdf`.

## PDF Requirements Implemented

- Submit loan application
- Multi-stage workflow processing
- Track status transitions
- Store decision outcomes
- Spring Boot layered architecture
- Spring Data JPA
- Bean validation
- Transaction management
- Entities: `LoanApplication`, `Verification`, `Approval`
- Workflow: `Submitted -> Verified -> Risk Assessment -> Approved/Rejected`
- State-machine style transition validation
- Idempotency handling through a unique `idempotencyKey`
- Concurrency control through optimistic locking
- Audit logging through the `loan-workflow-audit` logger
- Threshold-based approval/rejection
- Risk-based decision making
- Manual review cases
- Duplicate submissions
- Concurrent processing
- Partial failures protected by transactions

## Run

```bash
mvn spring-boot:run
```

Application URL:

```text
http://localhost:8080
```

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

H2 Console:

```text
http://localhost:8080/h2-console
```

JDBC URL:

```text
jdbc:h2:mem:loan_workflow
```

## Workflow

1. Submit a loan application.
2. Verify the submitted application.
3. Move the application into risk assessment.
4. Run the decision step.
5. The system stores the final decision as `APPROVED`, `REJECTED`, or `MANUAL_REVIEW`.

Invalid workflow jumps return `409 Conflict`.

## API

### Submit Loan Application

```http
POST /api/loan-applications
Content-Type: application/json
```

```json
{
  "applicantName": "Ravi Kumar",
  "loanAmount": 300000,
  "annualIncome": 1200000,
  "creditScore": 780,
  "idempotencyKey": "loan-001"
}
```

Submitting the same `idempotencyKey` returns the existing application instead of creating a duplicate.

### Verify

```http
POST /api/loan-applications/1/verify
Content-Type: application/json
```

```json
{
  "remarks": "Documents verified"
}
```

### Risk Assessment

```http
POST /api/loan-applications/1/risk-assessment
```

### Decision

```http
POST /api/loan-applications/1/decision
```

### Get Application

```http
GET /api/loan-applications/1
```

### List Applications

```http
GET /api/loan-applications
GET /api/loan-applications?status=APPROVED
```

## Decision Rules

- `REJECTED`: credit score below `600` or loan-to-income ratio above `0.50`
- `APPROVED`: amount up to `500000`, credit score at least `750`, and loan-to-income ratio up to `0.35`
- `MANUAL_REVIEW`: all cases between automatic approval and rejection thresholds

## Database Schema

The schema is in `src/main/resources/schema.sql`.

Tables:

- `loan_application`
- `verification`
- `approval`

The project intentionally keeps the schema to the PDF-named entities and workflow fields needed to run the requirement.
