package EasyFlow.example.EasyFlow.Entity;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "agents")
public class AgentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer agent_id;

    private String name;

    private String department;

  
    private String expertise;

    private Integer max_capacity;

    private Integer current_load;

    private Boolean is_available;

    public Integer getAgentId() {
        return agent_id;
    }

    public void setAgentId(Integer agent_id) {
        this.agent_id = agent_id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }

    public Integer getMaxCapacity() {
        return max_capacity;
    }

    public void setMaxCapacity(Integer max_capacity) {
        this.max_capacity = max_capacity;
    }

    public Integer getCurrentLoad() {
        return current_load;
    }

    public void setCurrentLoad(Integer current_load) {
        this.current_load = current_load;
    }

    public Boolean getIsAvailable() {
        return is_available;
    }

    public void setIsAvailable(Boolean is_available) {
        this.is_available = is_available;
    }
}