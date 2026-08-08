package EasyFlow.example.EasyFlow.DTO.response;

import java.util.List;

public class ClassifyVideoRespsonse {
    //   return {
    //     "subject":subject,
    //     "description":description,
    //     "attachment_type" : "video",
    //     "result" : result
    // }   

    private String subject ; 
    private String description ; 
    private String attachment_type ; 
    private List<String> result ; 
    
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
    public String getAttachment_type(){
        return attachment_type ; 
    }
    public void setAttachment_type(String attachment_type){
        this.attachment_type = attachment_type ; 
    }
    public List<String> getResult(){
        return result ; 
    }
    public void setResult(List<String> result){
        this.result = result ; 
    }
}
