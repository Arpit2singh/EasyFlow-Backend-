package EasyFlow.example.EasyFlow.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.time.LocalDateTime;
import java.util.UUID;
import jakarta.persistence.Id ;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="tickets")
public class TicketEntity {
    
// ticket_id         → UUID (Primary Key, DB generate karega)
@Id 
@GeneratedValue(strategy = GenerationType.UUID)
private UUID ticket_id  ;
public UUID getTicketId(){
    return ticket_id;
}
public void setTicketId(UUID ticket_id){
    this.ticket_id = ticket_id;
}

// subject           → String
private String subject ; 

public String getSubject(){
    return subject ; 
}
public void setSubject(String subject){
    this.subject = subject ; 
}

// description       → String
private String description ; 

public String getDescription(){
    return description ; 
}
public void setDescription(String description){
    this.description = description ; 
}
// category          → String
private String category ; 
public String getCategory(){
    return category ; 
}
public void setCategory(String category){
    this.category = category ; 
}

// priority          → String
private String priority ; 
public String getPriority(){
    return priority ; 
}
public void setPriority(String priority){
    this.priority = priority ; 
}

// assigned_agent_id → Integer
private Integer assigned_agent_id ; 
public Integer getAssigned_agent_id(){
    return assigned_agent_id ; 
}
public void setAssigned_agent_id(Integer assigned_agent_id){
    this.assigned_agent_id = assigned_agent_id ; 
}

// status            → String
private String status ; 
public String getStatus(){
    return status ; 
}
public void setStatus(String status){
    this.status = status ; 
}
// created_at        → LocalDateTime
private LocalDateTime created_at ; 
public LocalDateTime getCreatedat(){
    return created_at ; 
}
public void setCreatedat(LocalDateTime created_At){
    this.created_at = created_At ; 
}
// assigned_at       → LocalDateTime 
private LocalDateTime assigned_at ; 

public LocalDateTime getAssignedat(){
    return assigned_at ; 
}
public void setAssignedat(LocalDateTime assigned_at){
    this.assigned_at = assigned_at ; 
}



}
