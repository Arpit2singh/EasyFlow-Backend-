package EasyFlow.example.EasyFlow.Service.Implementation;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import EasyFlow.example.EasyFlow.DTO.requests.ClassificationRequest;
import EasyFlow.example.EasyFlow.DTO.requests.ClassifyImageRequest;
import EasyFlow.example.EasyFlow.DTO.requests.assignTicketRequest;
import EasyFlow.example.EasyFlow.DTO.requests.checkStatusRequest;
import EasyFlow.example.EasyFlow.DTO.requests.generateResponseRequest;
import EasyFlow.example.EasyFlow.DTO.response.ClassificationResponse;
import EasyFlow.example.EasyFlow.DTO.response.ClassifyImageResponse;
import EasyFlow.example.EasyFlow.DTO.response.ClassifyVideoRespsonse;
import EasyFlow.example.EasyFlow.DTO.response.TicketStatusResponse;
import EasyFlow.example.EasyFlow.DTO.response.assignTicketResponse;
import EasyFlow.example.EasyFlow.DTO.response.checkStatusResponse;
import EasyFlow.example.EasyFlow.DTO.response.generateResponse;
import EasyFlow.example.EasyFlow.Entity.TicketEntity;
import EasyFlow.example.EasyFlow.Repository.TicketRepository;
import EasyFlow.example.EasyFlow.Service.PythonAgentService;
import org.springframework.http.HttpEntity;


import java.io.IOException;
import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;


@Service
public class PythonServiceImpl implements PythonAgentService {
 
    @Autowired 
    private RestTemplate restTemplate ; 

    @Autowired
    private TicketRepository ticketRepository ; 

    @Value("${python.agent.base-url}")
    private String baseUrl ; 

    @Override
    public ClassificationResponse classifyTicket(String userInput){
        String url = baseUrl + "/classify-ticket" ;
        ClassificationRequest request = new ClassificationRequest() ; 
        request.set_user_input(userInput);
        ClassificationResponse response = restTemplate.postForObject(url, request, ClassificationResponse.class);   
        return response ; 
    }
    
    @Override
    public ClassifyImageResponse classifyImage(String subject, String description, List<MultipartFile> files){
       try {
        MultiValueMap<String ,Object>body = new LinkedMultiValueMap<>();
        body.add("subject" , subject) ; 
        body.add("description" , description) ; 

        for(MultipartFile file : files){
            ByteArrayResource resource = new ByteArrayResource(file.getBytes()){
            @Override 
            public String getFilename(){
                return file.getOriginalFilename() ; 
            }
            };
            body.add("image_file", resource); 
        }
        
        HttpHeaders headers = new HttpHeaders() ; 
        headers.setContentType(MediaType.MULTIPART_FORM_DATA) ; 
        HttpEntity<MultiValueMap<String , Object>> requestEntity = new HttpEntity<>(body , headers) ; 
        String url = baseUrl + "/intake"; 
        return restTemplate.postForObject(url , requestEntity , ClassifyImageResponse.class) ;
        

       } catch (IOException e) {
        throw new RuntimeException(e.getMessage()) ; 
       }
    }

        @Override
        public assignTicketResponse assignTicket(assignTicketRequest ticketData){
            String url = baseUrl + "/assign-ticket" ;
            String ticketID = ticketData.getTicket_id() ;  
            if(ticketRepository.existsById(UUID.fromString(ticketID)))
            {
                TicketEntity ticket = ticketRepository.findById(UUID.fromString(ticketID)).get() ; 
                ticket.setAssignedat(LocalDateTime.now());
                ticketRepository.save(ticket) ;
            }
            return restTemplate.postForObject(url , ticketData , assignTicketResponse.class) ;
        }

    @Override
    public generateResponse generateResponse(generateResponseRequest ticketIssue){
        String url = baseUrl + "/generate-response" ;
        return restTemplate.postForObject(url , ticketIssue, generateResponse.class ) ; 
    }

    @Override
    public checkStatusResponse checkStatus(String message, String sessionId){
        String url = baseUrl + "/check-status" ;
        checkStatusRequest checkrequest = new checkStatusRequest() ; 
        checkrequest.setMessage(message);
        checkrequest.setSession_id(sessionId); 
        return restTemplate.postForObject(url , checkrequest , checkStatusResponse.class) ;
    }
    
    @Override
    public TicketStatusResponse getTicketStatus(String ticketId){
        String url = baseUrl + "/ticket-status/" + ticketId ; 
        return restTemplate.getForObject(url , TicketStatusResponse.class) ;
    }

    @Override
    public ClassifyVideoRespsonse classifyVideo(String subject, String description, String videoUrl){
        String url = baseUrl + "/intake-video" ;
        MultiValueMap<String , Object> request = new LinkedMultiValueMap<>() ; 
        request.add("subject" , subject) ;
        request.add("description" , description) ;
        request.add("video_link" , videoUrl) ;
        HttpHeaders headers = new HttpHeaders() ; 
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
        HttpEntity<MultiValueMap<String,Object>> entity = new HttpEntity<>(request , headers) ; 
        return restTemplate.postForObject(url , entity , ClassifyVideoRespsonse.class) ;
    }


}
