package EasyFlow.example.EasyFlow.DTO.response;

public class TicketStatusResponse {
    private String ticket_id;
    private String subject;
    private String description;
    private String category;
    private String priority;
    private String status;
    private String created_at;
    private String assigned_at;
    private Integer assigned_agent_id;
    private String agent_name;
    private String agent_department;
    private String error;

    public String getTicket_id() { return ticket_id; }
    public void setTicket_id(String ticket_id) { this.ticket_id = ticket_id; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCreated_at() { return created_at; }
    public void setCreated_at(String created_at) { this.created_at = created_at; }

    public String getAssigned_at() { return assigned_at; }
    public void setAssigned_at(String assigned_at) { this.assigned_at = assigned_at; }

    public Integer getAssigned_agent_id() { return assigned_agent_id; }
    public void setAssigned_agent_id(Integer assigned_agent_id) { this.assigned_agent_id = assigned_agent_id; }

    public String getAgent_name() { return agent_name; }
    public void setAgent_name(String agent_name) { this.agent_name = agent_name; }

    public String getAgent_department() { return agent_department; }
    public void setAgent_department(String agent_department) { this.agent_department = agent_department; }

    public String getError() { return error; }
    public void setError(String error) { this.error = error; }
}