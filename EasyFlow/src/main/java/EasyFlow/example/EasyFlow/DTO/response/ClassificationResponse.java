package EasyFlow.example.EasyFlow.DTO.response;

public class ClassificationResponse {
    private String ticket_id ; 
    private String priority ; 
    private String category ; 
    private String description ; 

    public String getTicket_id() {
        return ticket_id;
    }

    public String getPriority() {
        return priority;
    }

    public String getCategory() {
        return category;
    }

    public String getDescription() {
        return description; 
    }
    public void setTicket_id(String ticket_id) {
        this.ticket_id = ticket_id;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}

