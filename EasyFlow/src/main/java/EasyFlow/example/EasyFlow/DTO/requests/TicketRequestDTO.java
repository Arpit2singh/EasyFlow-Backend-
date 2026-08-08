package EasyFlow.example.EasyFlow.DTO.requests;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;

public class TicketRequestDTO {
    
  
    @NotBlank(message = "Subject is required")
    private String subject;

    private String description;  

    @NotBlank(message = "Category is required")
    private String category;

    @NotBlank(message = "Priority is required")
    private String priority;

    private Integer assigned_agent_id;  

    private String status;  
    // getters-setters yahan likhna hai - tum khud karo
    public String getSubject(){
        return subject ; 
    }
    public void setSubject(String subject){
        this.subject = subject ; 
    }
    public String getDescription(){
        return description ; 
    }
    public void setDescription(String description){
         this.description = description ; 
    }

    public void setAssigned_agent_id(Integer assigned_agent_id){
        this.assigned_agent_id =  assigned_agent_id ; 
    }
    public Integer getAssigned_agent_id(){
        return assigned_agent_id ; 
    }

    public String getCategory(){
        return category ; 
    }
    public void setCategory(String category){
        this.category = category ; 
    }
    public String getPriority(){
        return priority ; 
    }
    public void setPriority(String priority){
        this.priority = priority ; 
    }
    public String getStatus(){
        return status ; 
    }
    public void setStatus(String status){
        this.status = status ; 
    }

}