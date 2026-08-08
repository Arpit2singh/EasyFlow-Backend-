package EasyFlow.example.EasyFlow.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import EasyFlow.example.EasyFlow.DTO.requests.assignTicketRequest;
import EasyFlow.example.EasyFlow.DTO.response.ClassificationResponse;
import EasyFlow.example.EasyFlow.DTO.response.ClassifyImageResponse;
import EasyFlow.example.EasyFlow.DTO.response.ClassifyVideoRespsonse;
import EasyFlow.example.EasyFlow.DTO.response.TicketStatusResponse;
import EasyFlow.example.EasyFlow.DTO.response.assignTicketResponse;
import EasyFlow.example.EasyFlow.Service.PythonAgentService;
import jakarta.validation.Valid;
import EasyFlow.example.EasyFlow.DTO.requests.generateResponseRequest;
import EasyFlow.example.EasyFlow.DTO.response.generateResponse;
import EasyFlow.example.EasyFlow.DTO.requests.checkStatusRequest;
import EasyFlow.example.EasyFlow.DTO.response.checkStatusResponse;

@RestController
public class PythonAgentController {
    @Autowired 
    private PythonAgentService pythonAgentService ; 
    
    @PostMapping("/classifyTicket")
    public ClassificationResponse classifyTicket(@RequestParam String userInput){
        return pythonAgentService.classifyTicket(userInput) ; 
    }    

    @PostMapping("/classify-Image")
    public ClassifyImageResponse classifyImage(@RequestParam String subject , @RequestParam String  description, @RequestParam List<MultipartFile>files){
        return pythonAgentService.classifyImage(subject, description, files) ; 
    } 
    
    @PostMapping("/assign-ticket")
    public assignTicketResponse assignTicket(@RequestBody assignTicketRequest ticketData){
        return pythonAgentService.assignTicket(ticketData) ;
    }
    
    @PostMapping("/generate-response")
    public generateResponse generateResponse(@Valid @RequestBody generateResponseRequest ticketIssue){
        return pythonAgentService.generateResponse(ticketIssue) ; 
    } 

    @PostMapping("/check-status")
    public checkStatusResponse checkStatus(@RequestParam String message, @RequestParam String sessionId){
        return pythonAgentService.checkStatus(message, sessionId) ; 
    }
    @GetMapping("/ticket-status/{ticketId}")
    public TicketStatusResponse getTicketStatus(@PathVariable String ticketId){
        return pythonAgentService.getTicketStatus(ticketId) ; 
    }
    
    @PostMapping("/classify-video")
    public ClassifyVideoRespsonse classifyVideo(@RequestParam String subject, @RequestParam String description, @RequestParam String videoUrl){
        return pythonAgentService.classifyVideo(subject, description, videoUrl) ; 
    }
    
}
