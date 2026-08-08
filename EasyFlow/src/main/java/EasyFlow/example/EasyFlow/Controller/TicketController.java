package EasyFlow.example.EasyFlow.Controller;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RestController;

import EasyFlow.example.EasyFlow.DTO.requests.TicketRequestDTO;
import EasyFlow.example.EasyFlow.Entity.TicketEntity;
import EasyFlow.example.EasyFlow.Service.TicketService;
import jakarta.validation.Valid;

import java.util.List;

@RestController
public class TicketController {

    @Autowired
    private TicketService ticketService;

    // TicketEntity createTicket(TicketEntity ticket) ;
    // String deleteTicket(UUID id) ;
    // List<TicketEntity>getAllTickets() ;
    // TicketEntity updateTicket(UUID id , TicketEntity updatedTicket) ;
    // TicketEntity getTicketById(UUID id) ;

    @PostMapping("createTicket")
    public TicketEntity createTicket(@Valid @RequestBody TicketRequestDTO ticket) {
        return ticketService.createTicket(ticket);
    }

    @DeleteMapping("deleteTicket/{id}")
    public String deleteTicket(@PathVariable UUID id) {
        return ticketService.deleteTicket(id);
    }

    @GetMapping("getAllTickets")
    public List<TicketEntity> getAllTickets() {
        return ticketService.getAllTickets();
    }

    @PutMapping("updateTicket/{id}")
    public TicketEntity updateTicket(@PathVariable UUID id, @RequestBody TicketRequestDTO ticket) {
        return ticketService.updateTicket(id, ticket);
    }

    @GetMapping("getTicketById/{id}")
    public TicketEntity getTicketById(@PathVariable UUID id) {
        return ticketService.getTicketById(id);
    }

    @GetMapping("getEscalatedTickets")
    public List<TicketEntity> getEscalatedTickets() {
        return ticketService.getEscalatedTickets();
    }
    @GetMapping("getEscalatedTime/{id}")
    public String getEscalatedTime(@PathVariable UUID id){
        return ticketService.getEscalatedTime(id);
    }

}
