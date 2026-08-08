package EasyFlow.example.EasyFlow.DTO.requests;

import jakarta.validation.constraints.NotBlank;

public class generateResponseRequest {
    @NotBlank(message = "Subject is required")
    private String subject;
    @NotBlank(message = "Description is required")
    private String description;
    public String getSubject() {
        return subject;
    }

    public String getDescription() {
        return description;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    public void setDescription(String description) {
        this.description = description;
    }
}
