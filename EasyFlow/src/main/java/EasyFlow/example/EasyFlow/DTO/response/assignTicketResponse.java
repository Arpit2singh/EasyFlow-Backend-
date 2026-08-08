package EasyFlow.example.EasyFlow.DTO.response;

public class assignTicketResponse {
//     {
//   "status": "success",
//   "message": "ticket sent to agent",
//   "assigned_agent_id": 4
// }

    private String status ; 
    private String message ; 
   

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

}
