package EasyFlow.example.EasyFlow.DTO.requests;
import com.fasterxml.jackson.annotation.JsonProperty;
public class ClassificationRequest {
    @JsonProperty("user_input")
    private String user_input ; 
    private String subject ; 
    private String description ;

    public void set_user_input(String user_input){
        this.user_input = user_input ; 
    }
    public String get_user_input(){
        return user_input; 
    }
    public void set_subject(String subject){
        this.subject = subject ; 
    }
    public String get_subject(){
        return subject ; 
    }
    public void set_description(String description){
        this.description = description ; 
    }
    public String get_description(){
        return description ; 
    }
} 
