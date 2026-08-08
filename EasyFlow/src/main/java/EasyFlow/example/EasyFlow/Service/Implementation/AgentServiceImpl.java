package EasyFlow.example.EasyFlow.Service.Implementation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import EasyFlow.example.EasyFlow.Service.AgentService;
import EasyFlow.example.EasyFlow.Repository.AgentRepository;
import EasyFlow.example.EasyFlow.DTO.requests.AgentRequestDTO;
import EasyFlow.example.EasyFlow.Entity.AgentEntity;
import EasyFlow.example.EasyFlow.DTO.response.AgentWorkloadResponse;
import EasyFlow.example.EasyFlow.DTO.response.TeamStatusResponse;
import java.util.List;
import java.util.ArrayList;

@Service
public class AgentServiceImpl implements AgentService {
    @Autowired
    private AgentRepository agentRepository;

    @Override
    public List<AgentEntity> getAllAgents() {
        return agentRepository.findAll();
    }

    @Override
    public AgentEntity getAgentById(Integer id) {
        return agentRepository.findById(id).orElseThrow(() -> new RuntimeException("Agent not found with id: " + id));
    }

    @Override
    public AgentEntity createAgent(AgentRequestDTO agent) {
        AgentEntity agentEntity = new AgentEntity();
        agentEntity.setName(agent.getName());
        agentEntity.setDepartment(agent.getDepartment());
        agentEntity.setExpertise(agent.getExpertise());
        agentEntity.setMaxCapacity(agent.getMax_capacity());
        agentEntity.setCurrentLoad(agent.getCurrent_load());
        agentEntity.setIsAvailable(agent.getIs_available());
        agentRepository.save(agentEntity);
        return agentEntity;
    }

    @Override
    public AgentEntity updateAgent(Integer id, AgentRequestDTO updatedAgent) {
        AgentEntity agentEntity = agentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found with id: " + id));
        agentEntity.setName(updatedAgent.getName());
        agentEntity.setDepartment(updatedAgent.getDepartment());
        agentEntity.setExpertise(updatedAgent.getExpertise());
        agentEntity.setMaxCapacity(updatedAgent.getMax_capacity());
        agentEntity.setCurrentLoad(updatedAgent.getCurrent_load());
        agentEntity.setIsAvailable(updatedAgent.getIs_available());
        agentRepository.save(agentEntity);
        return agentEntity;
    }

    @Override
    public String deleteAgent(Integer id) {
        AgentEntity agentEntity = agentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found with id: " + id));
        agentRepository.delete(agentEntity);
        return "Agent deleted successfully";
    }

    @Override
    public AgentEntity updateAgentStatus(Integer id, Boolean isAvailable) {
        AgentEntity agentEntity = agentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found with id: " + id));
        agentEntity.setIsAvailable(isAvailable);
        agentRepository.save(agentEntity);
        return agentEntity;
    }

    @Override
    public AgentEntity updateAgentLoad(Integer id, Integer currentLoad) {
        AgentEntity agentEntity = agentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Agent not found with id: " + id));
        agentEntity.setCurrentLoad(currentLoad);
        if (agentEntity.getMaxCapacity() != null && currentLoad != null) {
            agentEntity.setIsAvailable(currentLoad < agentEntity.getMaxCapacity());
        }
        agentRepository.save(agentEntity);
        return agentEntity;
    }

    @Override
    public List<AgentEntity> getAvailableAgents() {
        List<AgentEntity> availableAgents = new ArrayList<>();
        for (AgentEntity agent : agentRepository.findAll()) {
            if (Boolean.TRUE.equals(agent.getIsAvailable())) {
                availableAgents.add(agent);
            }
        }
        return availableAgents;
    }

    @Override
    public List<AgentEntity> getAgentsByDepartment(String department) {
        List<AgentEntity> agents = new ArrayList<>();
        for (AgentEntity agent : agentRepository.findAll()) {
            if (agent.getDepartment() != null && agent.getDepartment().equalsIgnoreCase(department)) {
                agents.add(agent);
            }
        }
        return agents;
    }

    @Override
    public TeamStatusResponse getTeamStatus() {
        List<AgentEntity> agents = agentRepository.findAll();
        int totalAgents = agents.size();
        int availableAgents = 0;
        int totalCurrentLoad = 0;
        int totalMaxCapacity = 0;
        int overloadedAgents = 0;

        for (AgentEntity agent : agents) {
            int currentLoad = safeInteger(agent.getCurrentLoad());
            int maxCapacity = safeInteger(agent.getMaxCapacity());
            totalCurrentLoad += currentLoad;
            totalMaxCapacity += maxCapacity;

            if (Boolean.TRUE.equals(agent.getIsAvailable())) {
                availableAgents++;
            }
            if (maxCapacity > 0 && currentLoad > maxCapacity) {
                overloadedAgents++;
            }
        }

        TeamStatusResponse response = new TeamStatusResponse();
        response.setTotal_agents(totalAgents);
        response.setAvailable_agents(availableAgents);
        response.setBusy_agents(totalAgents - availableAgents);
        response.setOverloaded_agents(overloadedAgents);
        response.setTotal_current_load(totalCurrentLoad);
        response.setTotal_max_capacity(totalMaxCapacity);
        response.setLoad_utilization_percentage(calculatePercentage(totalCurrentLoad, totalMaxCapacity));
        response.setTeam_status(buildTeamStatusMessage(totalAgents, availableAgents, overloadedAgents, totalCurrentLoad,
                totalMaxCapacity));
        return response;
    }

    @Override
    public List<AgentWorkloadResponse> getAgentWorkloads() {
        List<AgentWorkloadResponse> responses = new ArrayList<>();
        for (AgentEntity agent : agentRepository.findAll()) {
            AgentWorkloadResponse response = new AgentWorkloadResponse();
            response.setAgent_id(agent.getAgentId());
            response.setName(agent.getName());
            response.setDepartment(agent.getDepartment());
            response.setCurrent_load(agent.getCurrentLoad());
            response.setMax_capacity(agent.getMaxCapacity());
            response.setIs_available(agent.getIsAvailable());
            response.setLoad_percentage(
                    calculatePercentage(safeInteger(agent.getCurrentLoad()), safeInteger(agent.getMaxCapacity())));
            response.setLoad_status(buildLoadStatus(agent));
            responses.add(response);
        }
        return responses;
    }

    private int safeInteger(Integer value) {
        return value == null ? 0 : value;
    }

    private Double calculatePercentage(int currentLoad, int maxCapacity) {
        if (maxCapacity <= 0) {
            return 0.0;
        }
        return Math.round((currentLoad * 100.0 / maxCapacity) * 100.0) / 100.0;
    }

    private String buildTeamStatusMessage(int totalAgents, int availableAgents, int overloadedAgents,
            int totalCurrentLoad, int totalMaxCapacity) {
        return "Team has " + totalAgents + " agents, " + availableAgents + " available, " + overloadedAgents
                + " overloaded, with " + totalCurrentLoad + " active tickets out of " + totalMaxCapacity + " capacity.";
    }

    private String buildLoadStatus(AgentEntity agent) {
        int currentLoad = safeInteger(agent.getCurrentLoad());
        int maxCapacity = safeInteger(agent.getMaxCapacity());

        if (maxCapacity <= 0) {
            return "Capacity not set";
        }
        if (currentLoad >= maxCapacity) {
            return currentLoad > maxCapacity ? "Overloaded" : "At capacity";
        }
        if (currentLoad >= Math.max(1, (int) Math.floor(maxCapacity * 0.8))) {
            return "Near capacity";
        }
        if (Boolean.TRUE.equals(agent.getIsAvailable())) {
            return "Available";
        }
        return "Busy";
    }

}
