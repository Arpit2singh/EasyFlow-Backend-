package EasyFlow.example.EasyFlow.Exception;

public class TicketNotFoundException extends RuntimeException{
    public TicketNotFoundException(String message){
        super(message) ; 
    }
}
