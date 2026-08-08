# EasyFlow API Reference

This document lists the current controller routes, request inputs, and response payloads for frontend integration.

## General Notes

- There is no global API prefix or class-level `@RequestMapping`, so the routes are mounted exactly as shown below.
- Most endpoints return JSON.
- `AgentController` also exposes alternate route aliases for the same operation.
- Use `multipart/form-data` for image classification.
- Request field names are the actual JSON/query parameter names used by the controllers and DTOs.

## AgentController

Base controller for manual agent management and team status tracking.

### Create Agent

`POST /createAgent`

Alias: `POST /addAgent`

Request body:

```json
{
  "name": "Asha Khan",
  "department": "Support",
  "expertise": "Billing, Payments",
  "max_capacity": 12,
  "current_load": 3,
  "is_available": true
}
```

Response: `AgentEntity`

```json
{
  "agentId": 1,
  "name": "Asha Khan",
  "department": "Support",
  "expertise": "Billing, Payments",
  "maxCapacity": 12,
  "currentLoad": 3,
  "isAvailable": true
}
```

### Get All Agents

`GET /getAllAgents`

Alias: `GET /agents`

Response: array of `AgentEntity`

### Get Agent By Id

`GET /getAgentById/{id}`

Alias: `GET /agents/{id}`

Path parameter:

- `id` - integer agent id

Response: `AgentEntity`

### Update Agent

`PUT /updateAgent/{id}`

Alias: `PUT /agents/{id}`

Request body:

```json
{
  "name": "Asha Khan",
  "department": "Support",
  "expertise": "Billing, Payments, Refunds",
  "max_capacity": 15,
  "current_load": 5,
  "is_available": true
}
```

Response: updated `AgentEntity`

### Delete Agent

`DELETE /deleteAgent/{id}`

Alias: `DELETE /agents/{id}`

Response:

```json
"Agent deleted successfully"
```

### Update Agent Status

`PATCH /updateAgentStatus/{id}?isAvailable=true`

Alias: `PATCH /agents/{id}/status?isAvailable=true`

Query parameters:

- `isAvailable` - boolean

Response: updated `AgentEntity`

### Update Agent Load

`PATCH /updateAgentLoad/{id}?currentLoad=5`

Alias: `PATCH /agents/{id}/load?currentLoad=5`

Query parameters:

- `currentLoad` - integer

Response: updated `AgentEntity`

### Team Status

`GET /agent-team-status`

Alias: `GET /agents/team-status`

Response: `TeamStatusResponse`

```json
{
  "total_agents": 8,
  "available_agents": 5,
  "busy_agents": 3,
  "overloaded_agents": 1,
  "total_current_load": 41,
  "total_max_capacity": 72,
  "load_utilization_percentage": 56.94,
  "team_status": "Team has 8 agents, 5 available, 1 overloaded, with 41 active tickets out of 72 capacity."
}
```

### Agent Workloads

`GET /agent-workloads`

Alias: `GET /agents/workloads`

Response: array of `AgentWorkloadResponse`

```json
[
  {
    "agent_id": 1,
    "name": "Asha Khan",
    "department": "Support",
    "current_load": 5,
    "max_capacity": 12,
    "is_available": true,
    "load_percentage": 41.67,
    "load_status": "Near capacity"
  }
]
```

### Available Agents

`GET /availableAgents`

Alias: `GET /agents/available`

Response: array of `AgentEntity`

### Agents By Department

`GET /agents/department/{department}`

Path parameter:

- `department` - department name, for example `Support`

Response: array of `AgentEntity`

## TicketController

### Create Ticket

`POST /createTicket`

Request body:

```json
{
  "subject": "Unable to export invoice",
  "description": "PDF export fails on the billing page",
  "category": "TECHNICAL",
  "priority": "HIGH",
  "assigned_agent_id": 1,
  "status": "OPEN"
}
```

Response: `TicketEntity`

### Get All Tickets

`GET /getAllTickets`

Response: array of `TicketEntity`

### Get Ticket By Id

`GET /getTicketById/{id}`

Path parameter:

- `id` - UUID ticket id

Response: `TicketEntity`

### Update Ticket

`PUT /updateTicket/{id}`

Request body:

```json
{
  "subject": "Unable to export invoice",
  "description": "PDF export fails on the billing page",
  "category": "TECHNICAL",
  "priority": "HIGH",
  "assigned_agent_id": 1,
  "status": "ESCALATED"
}
```

Response: updated `TicketEntity`

### Delete Ticket

`DELETE /deleteTicket/{id}`

Response:

```json
"Ticket has been deleted"
```

### Escalated Tickets

`GET /getEscalatedTickets`

Response: array of `TicketEntity` filtered by status `escalated`

## PythonAgentController

These endpoints are used for AI-assisted classification, ticket assignment, and status messaging.

### Classify Ticket

`POST /classifyTicket?userInput=...`

Query parameters:

- `userInput` - raw ticket text

Response: `ClassificationResponse`

```json
{
  "ticket_id": "8f3b2c1a-4e5f-6a7b-8c9d-0e1f2a3b4c5d",
  "priority": "high",
  "category": "TECHNICAL_ISSUE",
  "description": "Dashboard crash during PDF export"
}
```

### Classify Image

`POST /classify-Image?subject=...&description=...&files=...`

Query parameters:

- `subject` - short issue title
- `description` - issue description
- `files` - one or more uploaded image files

Content type: `multipart/form-data`

Response: `ClassifyImageResponse`

```json
{
  "subject": "Login page error",
  "description": "Screenshot shows a 500 error",
  "attachment_type": "image",
  "result": ["login error", "server error"]
}
```

### Assign Ticket

`POST /assign-ticket`

Request body:

```json
{
  "ticket_id": "8f3b2c1a-4e5f-6a7b-8c9d-0e1f2a3b4c5d",
  "category": "TECHNICAL_ISSUE",
  "priority": "high",
  "description": "Dashboard crash during monthly billing report PDF export due to server 500 error."
}
```

Response: `assignTicketResponse`

```json
{
  "status": "success",
  "message": "ticket sent to agent"
}
```

### Generate Response

`POST /generate-response`

Request body:

```json
{
  "subject": "Unable to export invoice",
  "description": "PDF export fails on the billing page"
}
```

Response: `generateResponse`

```json
{
  "customer_response": "...",
  "internal_summary": "..."
}
```

### Check Status

`POST /check-status?message=...&sessionId=...`

Query parameters:

- `message` - user message
- `sessionId` - session id used by the AI flow

Response: `checkStatusResponse`

```json
{
  "response": "Hello! I looked up ticket #8f3b2c1a for you...",
  "session_id": "abc123",
  "ticket_id_detected": "8f3b2c1a"
}
```

### Ticket Status

`GET /ticket-status/{ticketId}`

Path parameter:

- `ticketId` - ticket id as a string

Response: `TicketStatusResponse`

```json
{
  "ticket_id": "8f3b2c1a",
  "subject": "Unable to export invoice",
  "description": "PDF export fails on the billing page",
  "category": "TECHNICAL",
  "priority": "HIGH",
  "status": "IN_PROGRESS",
  "created_at": "2026-08-08T10:30:00",
  "assigned_at": "2026-08-08T10:35:00",
  "assigned_agent_id": 1,
  "agent_name": "Asha Khan",
  "agent_department": "Support",
  "error": null
}
```

### Classify Video

`POST /classify-video?subject=...&description=...&videoUrl=...`

Query parameters:

- `subject` - short issue title
- `description` - issue description
- `videoUrl` - video URL

Response: `ClassifyVideoRespsonse`

```json
{
  "subject": "Login issue",
  "description": "Video shows session timeout",
  "attachment_type": "video",
  "result": ["session timeout", "auth flow issue"]
}
```

## Frontend Integration Notes

- Agent IDs are integers.
- Ticket IDs are UUIDs for ticket CRUD endpoints.
- `TicketController` returns the raw entity model, while `PythonAgentController` returns DTOs tailored for AI and status flows.
- The agent workload and team status endpoints are the best fit for dashboards.
- The escalated tickets endpoint is `GET /getEscalatedTickets`.
