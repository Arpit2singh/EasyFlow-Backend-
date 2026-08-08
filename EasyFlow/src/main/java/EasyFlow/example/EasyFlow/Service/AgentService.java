package EasyFlow.example.EasyFlow.Service;

import java.util.List;
import EasyFlow.example.EasyFlow.DTO.requests.AgentRequestDTO;
import EasyFlow.example.EasyFlow.Entity.AgentEntity;
import EasyFlow.example.EasyFlow.DTO.response.AgentWorkloadResponse;
import EasyFlow.example.EasyFlow.DTO.response.TeamStatusResponse;

public interface AgentService {
    List<AgentEntity> getAllAgents();

    AgentEntity getAgentById(Integer id);

    AgentEntity createAgent(AgentRequestDTO agent);

    String deleteAgent(Integer id);

    AgentEntity updateAgent(Integer id, AgentRequestDTO updatedAgent);

    AgentEntity updateAgentStatus(Integer id, Boolean isAvailable);

    AgentEntity updateAgentLoad(Integer id, Integer currentLoad);

    List<AgentEntity> getAvailableAgents();

    List<AgentEntity> getAgentsByDepartment(String department);

    TeamStatusResponse getTeamStatus();

    List<AgentWorkloadResponse> getAgentWorkloads();
}