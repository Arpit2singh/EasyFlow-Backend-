package EasyFlow.example.EasyFlow.Service;

import org.springframework.web.multipart.MultipartFile;

import EasyFlow.example.EasyFlow.DTO.requests.assignTicketRequest;
import EasyFlow.example.EasyFlow.DTO.requests.generateResponseRequest;
import EasyFlow.example.EasyFlow.DTO.response.ClassificationResponse;
import EasyFlow.example.EasyFlow.DTO.response.ClassifyImageResponse;
import EasyFlow.example.EasyFlow.DTO.response.ClassifyVideoRespsonse;
import EasyFlow.example.EasyFlow.DTO.response.TicketStatusResponse;
import EasyFlow.example.EasyFlow.DTO.response.assignTicketResponse;
import EasyFlow.example.EasyFlow.DTO.response.checkStatusResponse;
import EasyFlow.example.EasyFlow.DTO.response.generateResponse;

import java.util.List;
import java.util.Map;
public interface PythonAgentService {
    
     ClassificationResponse classifyTicket(String userInput) ; 
     ClassifyImageResponse classifyImage(String subject, String description, List<MultipartFile> images) ;
     assignTicketResponse assignTicket(assignTicketRequest ticketData) ;     
     generateResponse generateResponse(generateResponseRequest ticketIssue) ; 
     checkStatusResponse checkStatus(String message, String sessionId);
     TicketStatusResponse getTicketStatus(String ticketId) ; 
     ClassifyVideoRespsonse classifyVideo(String subject, String description, String videoUrl) ;
}
