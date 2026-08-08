package EasyFlow.example.EasyFlow.DTO.requests;

public class AgentRequestDTO {
    
//     ## Table `agents`

// ### Columns

// | Name | Type | Constraints |
// |------|------|-------------|
// | `agent_id` | `int4` | Primary |
// | `name` | `varchar` |  |
// | `department` | `varchar` |  |
// | `expertise` | `_text` |  |
// | `max_capacity` | `int4` |  Nullable |
// | `current_load` | `int4` |  Nullable |
// | `is_available` | `bool` |  Nullable |

   private String name ;
   private String department ;
   private String expertise ;
   private Integer max_capacity ;
   private Integer current_load ;
   private Boolean is_available  ;
        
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
   public Integer getMax_capacity() {
      return max_capacity;
   }
   public void setMax_capacity(Integer max_capacity) {
      this.max_capacity = max_capacity;
   }
   public Integer getCurrent_load() {
      return current_load;
   }
   public void setCurrent_load(Integer current_load) {
      this.current_load = current_load;
   }
   public Boolean getIs_available() {
      return is_available;
   }
   public void setIs_available(Boolean is_available) {
      this.is_available = is_available;
   }
   

}
