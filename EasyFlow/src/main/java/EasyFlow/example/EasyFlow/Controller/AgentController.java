package EasyFlow.example.EasyFlow.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import EasyFlow.example.EasyFlow.DTO.requests.AgentRequestDTO;
import EasyFlow.example.EasyFlow.DTO.response.AgentWorkloadResponse;
import EasyFlow.example.EasyFlow.DTO.response.TeamStatusResponse;
import EasyFlow.example.EasyFlow.Entity.AgentEntity;
import EasyFlow.example.EasyFlow.Service.AgentService;
import jakarta.validation.Valid;

@RestController
public class AgentController {

    @Autowired
    private AgentService agentService;

    @PostMapping({ "/createAgent", "/addAgent" })
    public AgentEntity createAgent(@Valid @RequestBody AgentRequestDTO agent) {
        return agentService.createAgent(agent);
    }

    @GetMapping({ "/getAllAgents", "/agents" })
    public List<AgentEntity> getAllAgents() {
        return agentService.getAllAgents();
    }

    @GetMapping({ "/getAgentById/{id}", "/agents/{id}" })
    public AgentEntity getAgentById(@PathVariable Integer id) {
        return agentService.getAgentById(id);
    }

    @PutMapping({ "/updateAgent/{id}", "/agents/{id}" })
    public AgentEntity updateAgent(@PathVariable Integer id, @RequestBody AgentRequestDTO agent) {
        return agentService.updateAgent(id, agent);
    }

    @DeleteMapping({ "/deleteAgent/{id}", "/agents/{id}" })
    public String deleteAgent(@PathVariable Integer id) {
        return agentService.deleteAgent(id);
    }

    @PatchMapping({ "/updateAgentStatus/{id}", "/agents/{id}/status" })
    public AgentEntity updateAgentStatus(@PathVariable Integer id, @RequestParam Boolean isAvailable) {
        return agentService.updateAgentStatus(id, isAvailable);
    }

    @PatchMapping({ "/updateAgentLoad/{id}", "/agents/{id}/load" })
    public AgentEntity updateAgentLoad(@PathVariable Integer id, @RequestParam Integer currentLoad) {
        return agentService.updateAgentLoad(id, currentLoad);
    }

    @GetMapping({ "/agent-team-status", "/agents/team-status" })
    public TeamStatusResponse getTeamStatus() {
        return agentService.getTeamStatus();
    }

    @GetMapping({ "/agent-workloads", "/agents/workloads" })
    public List<AgentWorkloadResponse> getAgentWorkloads() {
        return agentService.getAgentWorkloads();
    }

    @GetMapping({ "/availableAgents", "/agents/available" })
    public List<AgentEntity> getAvailableAgents() {
        return agentService.getAvailableAgents();
    }

    @GetMapping("/agents/department/{department}")
    public List<AgentEntity> getAgentsByDepartment(@PathVariable String department) {
        return agentService.getAgentsByDepartment(department);
    }
}