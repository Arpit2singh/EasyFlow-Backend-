package EasyFlow.example.EasyFlow.Service;

import java.util.UUID;
import java.util.List;

import EasyFlow.example.EasyFlow.DTO.requests.TicketRequestDTO;
import EasyFlow.example.EasyFlow.Entity.TicketEntity;
import EasyFlow.example.EasyFlow.Entity.AgentEntity;
import EasyFlow.example.EasyFlow.DTO.requests.AgentRequestDTO;

public interface TicketService {
   TicketEntity createTicket(TicketRequestDTO ticket) ; 
   String deleteTicket(UUID id) ; 
   List<TicketEntity>getAllTickets() ; 
   TicketEntity updateTicket(UUID id , TicketRequestDTO updatedTicket) ; 
   TicketEntity getTicketById(UUID id)  ;
   List<TicketEntity> getEscalatedTickets() ;
   String getEscalatedTime(UUID id) ; 
}

                  