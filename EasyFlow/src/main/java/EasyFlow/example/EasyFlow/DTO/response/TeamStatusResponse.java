package EasyFlow.example.EasyFlow.DTO.response;

public class TeamStatusResponse {

    private Integer total_agents;
    private Integer available_agents;
    private Integer busy_agents;
    private Integer overloaded_agents;
    private Integer total_current_load;
    private Integer total_max_capacity;
    private Double load_utilization_percentage;
    private String team_status;

    public Integer getTotal_agents() {
        return total_agents;
    }

    public void setTotal_agents(Integer total_agents) {
        this.total_agents = total_agents;
    }

    public Integer getAvailable_agents() {
        return available_agents;
    }

    public void setAvailable_agents(Integer available_agents) {
        this.available_agents = available_agents;
    }

    public Integer getBusy_agents() {
        return busy_agents;
    }

    public void setBusy_agents(Integer busy_agents) {
        this.busy_agents = busy_agents;
    }

    public Integer getOverloaded_agents() {
        return overloaded_agents;
    }

    public void setOverloaded_agents(Integer overloaded_agents) {
        this.overloaded_agents = overloaded_agents;
    }

    public Integer getTotal_current_load() {
        return total_current_load;
    }

    public void setTotal_current_load(Integer total_current_load) {
        this.total_current_load = total_current_load;
    }

    public Integer getTotal_max_capacity() {
        return total_max_capacity;
    }

    public void setTotal_max_capacity(Integer total_max_capacity) {
        this.total_max_capacity = total_max_capacity;
    }

    public Double getLoad_utilization_percentage() {
        return load_utilization_percentage;
    }

    public void setLoad_utilization_percentage(Double load_utilization_percentage) {
        this.load_utilization_percentage = load_utilization_percentage;
    }

    public String getTeam_status() {
        return team_status;
    }

    public void setTeam_status(String team_status) {
        this.team_status = team_status;
    }
}