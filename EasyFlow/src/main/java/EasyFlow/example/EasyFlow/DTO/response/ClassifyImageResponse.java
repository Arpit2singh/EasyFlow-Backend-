package EasyFlow.example.EasyFlow.DTO.response;

import java.util.List;
//   "subject" : subject,
//              "description" : description,
//              "attachment_type" : "image", 
//              "result" : result
public class ClassifyImageResponse {
    private String subject ;
    private String description ;
    private List<String> result ;
    private String attachment_type ;

    public String getSubject() {
        return subject;
    }

    public String getDescription() {
        return description;
    }

    public List<String> getResult() {
        return result;
    }

    public String getAttachment_type() {
        return attachment_type;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setResult(List<String> result) {
        this.result = result;
    }

    public void setAttachment_type(String attachment_type) {
        this.attachment_type = (attachment_type == null) ? "image"  : attachment_type ;
    }
}
