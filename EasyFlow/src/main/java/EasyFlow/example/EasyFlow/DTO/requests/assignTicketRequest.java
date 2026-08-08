package EasyFlow.example.EasyFlow.DTO.requests;

public class assignTicketRequest {
    // {
//   "ticket_id": "8f3b2c1a-4e5f-6a7b-8c9d-0e1f2a3b4c5d",
//   "category": "TECHNICAL_ISSUE",
//   "priority": "high",
//   "description": "Dashboard crash during monthly billing report PDF export due to server 500 error."
// }
   
    private String ticket_id ; 
    private String category ; 
    private String priority ; 
    private String description ; 

    public String getTicket_id() {
        return ticket_id;
    }

    public void setTicket_id(String ticket_id) {
        this.ticket_id = ticket_id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
    

}
