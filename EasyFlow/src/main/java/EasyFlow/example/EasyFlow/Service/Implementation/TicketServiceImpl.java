package EasyFlow.example.EasyFlow.Service.Implementation;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import EasyFlow.example.EasyFlow.DTO.requests.TicketRequestDTO;
import EasyFlow.example.EasyFlow.Entity.TicketEntity;
import EasyFlow.example.EasyFlow.Exception.TicketNotFoundException;
import EasyFlow.example.EasyFlow.Repository.TicketRepository;
import EasyFlow.example.EasyFlow.Service.TicketService;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;
@Service
public class TicketServiceImpl implements TicketService {

    @Autowired
    private TicketRepository ticketRepository ; 

    @Override 
    public String deleteTicket(UUID id){
       
        if(ticketRepository.existsById(id)){
            ticketRepository.deleteById(id);
            return "Ticket has been deleted" ; 
        }
        else return "id not Found or some error has been occured" ; 
    }

    @Override
    public List<TicketEntity>getAllTickets(){
       return ticketRepository.findAll() ; 
    }

    @Override
    public TicketEntity createTicket(TicketRequestDTO ticket){
    TicketEntity ticketrepo = new TicketEntity();
    ticketrepo.setSubject(ticket.getSubject());
    ticketrepo.setDescription(ticket.getDescription());
    ticketrepo.setCategory(ticket.getCategory());
    ticketrepo.setPriority(ticket.getPriority());
    ticketrepo.setStatus(ticket.getStatus() != null ? ticket.getStatus() : "OPEN");
    ticketrepo.setCreatedat(LocalDateTime.now());
    ticketRepository.save(ticketrepo) ; 
        return ticketrepo ;
    }
    @Override
    public TicketEntity updateTicket(UUID id  , TicketRequestDTO ticket){
        
        if(ticketRepository.existsById(id)){
            TicketEntity currEntity = ticketRepository.findById(id).orElse(null);  
            currEntity.setSubject(ticket.getSubject()) ; 
            currEntity.setStatus(ticket.getStatus()); 
            currEntity.setPriority(ticket.getPriority()); 
           
            currEntity.setCategory(ticket.getCategory());
            currEntity.setDescription(ticket.getDescription());
            currEntity.setAssigned_agent_id(ticket.getAssigned_agent_id());
            return ticketRepository.save(currEntity); 
        }
        else return null; 

    }

    @Override
    public TicketEntity getTicketById(UUID id){
        return ticketRepository.findById(id).orElseThrow(()-> new TicketNotFoundException("Ticket not found with id: " + id)) ; 
    }
    
    @Override
    public List<TicketEntity> getEscalatedTickets() {
        return ticketRepository.findByStatus("escalated") ;
    }

    @Override
    public String getEscalatedTime(UUID id){
        if(ticketRepository.existsById(id)){
            TicketEntity currTicket = ticketRepository.findById(id).get() ; 
            if(currTicket.getStatus().equals("escalated")){
                return "0" ; 
            }
            else {
                
                LocalDateTime Deadline = currTicket.getCreatedat().plusMinutes(15); 
                long timeleft = Duration.between(LocalDateTime.now(), Deadline).toMinutes();
                if(timeleft<0){
                    return "0" ; 
                }
                else return String.valueOf(timeleft) ;  
            }
        }
        else return "Ticket Not Found" ;
    }
    
}
