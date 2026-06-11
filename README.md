# CaseWork API

This API provides endpoints for managing case work records. It allows users to create, update, delete, and retrieve case work details.

## Endpoints

### 1. Fetch Case Work by ID
**GET** `/api/caseworkers/{caseNumber}`  
Fetches a specific case work by its unique identifier.

- **Path Parameter**:  
  `caseNumber` (UUID) - The unique identifier of the case work.

- **Response**:
    - **200 OK**: Returns the case work details.
    - **404 Not Found**: If the case work does not exist.

---

### 2. Create Case Work
**POST** `/api/caseworkers`  
Creates a new case work record.

- **Request Body**:
  ```json
  {
    "title": "string",
    "description": "string",
    "dueDate": "string (dd-MM-yyyy)"
  }