package EasyFlow.example.EasyFlow.DTO.response;

public class AgentWorkloadResponse {

    private Integer agent_id;
    private String name;
    private String department;
    private Integer current_load;
    private Integer max_capacity;
    private Boolean is_available;
    private Double load_percentage;
    private String load_status;

    public Integer getAgent_id() {
        return agent_id;
    }

    public void setAgent_id(Integer agent_id) {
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

    public Integer getCurrent_load() {
        return current_load;
    }

    public void setCurrent_load(Integer current_load) {
        this.current_load = current_load;
    }

    public Integer getMax_capacity() {
        return max_capacity;
    }

    public void setMax_capacity(Integer max_capacity) {
        this.max_capacity = max_capacity;
    }

    public Boolean getIs_available() {
        return is_available;
    }

    public void setIs_available(Boolean is_available) {
        this.is_available = is_available;
    }

    public Double getLoad_percentage() {
        return load_percentage;
    }

    public void setLoad_percentage(Double load_percentage) {
        this.load_percentage = load_percentage;
    }

    public String getLoad_status() {
        return load_status;
    }

    public void setLoad_status(String load_status) {
        this.load_status = load_status;
    }
}