package EasyFlow.example.EasyFlow.DTO.response;

import org.aspectj.weaver.loadtime.Agent;

import jakarta.persistence.criteria.CriteriaBuilder.In;

public class checkStatusResponse {
// "Hello! I looked up ticket #8f3b2c1a for you.

// Status: In Progress
// Assigned Handler: Engineering / DevOps Team (Agent ID: 4)
// Priority: High
// Latest Update: The team has identified an issue with the PDF export library and is deploying a hotfix. Expected resolution is within 2 hours."
    private String response;
    private String session_id;
    private String ticket_id_detected;

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public String getSession_id() {
        return session_id;
    }

    public void setSession_id(String session_id) {
        this.session_id = session_id;
    }

    public String getTicket_id_detected() {
        return ticket_id_detected;
    }

    public void setTicket_id_detected(String ticket_id_detected) {
        this.ticket_id_detected = ticket_id_detected;
    }
}
