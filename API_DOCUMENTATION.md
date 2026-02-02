# API Documentation - UDTMS-GRA

## Authentication

All API requests (except login and register) require JWT authentication token in the Authorization header:

```
Authorization: Bearer <token>
```

### Register User

**Endpoint**: `POST /api/auth/register`

**Request Body**:
```json
{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "securepassword",
  "fullName": "John Doe",
  "phoneNumber": "+233123456789",
  "roles": ["ROLE_TAXPAYER"]
}
```

**Response**:
```json
{
  "success": true,
  "message": "User registered successfully!",
  "data": null
}
```

### Login

**Endpoint**: `POST /api/auth/login`

**Request Body**:
```json
{
  "username": "john_doe",
  "password": "securepassword"
}
```

**Response**:
```json
{
  "success": true,
  "message": "Login successful!",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "type": "Bearer",
    "id": 1,
    "username": "john_doe",
    "email": "john@example.com",
    "roles": ["ROLE_TAXPAYER"]
  }
}
```

## Taxpayer Management

### Register Taxpayer Profile

**Endpoint**: `POST /api/taxpayer/register`  
**Auth**: Required (TAXPAYER or ADMIN)

**Request Body**:
```json
{
  "tin": "1234567890",
  "taxpayerType": "INDIVIDUAL",
  "businessName": "John's Business",
  "businessType": "Retail",
  "registrationNumber": "BN12345",
  "address": "123 Main Street",
  "city": "Accra",
  "region": "Greater Accra",
  "postalCode": "GA-123-4567"
}
```

### Get Taxpayer Profile

**Endpoint**: `GET /api/taxpayer/profile`  
**Auth**: Required

### Get Taxpayer by TIN

**Endpoint**: `GET /api/taxpayer/tin/{tin}`  
**Auth**: Required (TAX_OFFICER or ADMIN)

## Tax Filing

### Create Tax Filing

**Endpoint**: `POST /api/filing/create`  
**Auth**: Required (TAXPAYER or ADMIN)

**Request Body**:
```json
{
  "taxpayerId": 1,
  "taxType": "INCOME_TAX",
  "taxPeriod": "2026-Q1",
  "dueDate": "2026-04-30",
  "grossIncome": 50000.00,
  "deductions": 5000.00,
  "taxableIncome": 45000.00,
  "taxAmount": 6750.00,
  "notes": "Q1 2026 Income Tax Filing"
}
```

### Submit Tax Filing

**Endpoint**: `POST /api/filing/{id}/submit`  
**Auth**: Required

### Get Filings by Status

**Endpoint**: `GET /api/filing/status/{status}`  
**Auth**: Required (TAX_OFFICER or ADMIN)

**Statuses**: DRAFT, SUBMITTED, UNDER_REVIEW, APPROVED, REJECTED

## Payment

### Create Payment

**Endpoint**: `POST /api/payment/create`  
**Auth**: Required (TAXPAYER or ADMIN)

**Request Body**:
```json
{
  "taxpayerId": 1,
  "taxFilingId": 5,
  "amount": 6750.00,
  "paymentMethod": "MOBILE_MONEY",
  "description": "Payment for Income Tax Q1 2026"
}
```

### Process Payment

**Endpoint**: `POST /api/payment/{id}/process`  
**Auth**: Required

### Get Payment History

**Endpoint**: `GET /api/payment/taxpayer/{taxpayerId}`  
**Auth**: Required

## Compliance

### Perform Compliance Check

**Endpoint**: `POST /api/compliance/check/{taxpayerId}?complianceType={type}`  
**Auth**: Required (TAX_OFFICER, AUDITOR, or ADMIN)

**Compliance Types**:
- FILING_COMPLIANCE
- PAYMENT_COMPLIANCE
- DOCUMENTATION_COMPLIANCE
- TAX_AUDIT
- ROUTINE_CHECK

### Get Non-Compliant Records

**Endpoint**: `GET /api/compliance/non-compliant`  
**Auth**: Required (TAX_OFFICER, AUDITOR, or ADMIN)

## Error Responses

All error responses follow this format:

```json
{
  "success": false,
  "message": "Error description",
  "data": null
}
```

### HTTP Status Codes

- `200 OK` - Successful request
- `201 Created` - Resource created successfully
- `400 Bad Request` - Invalid request data
- `401 Unauthorized` - Authentication required
- `403 Forbidden` - Insufficient permissions
- `404 Not Found` - Resource not found
- `500 Internal Server Error` - Server error
