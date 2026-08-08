package EasyFlow.example.EasyFlow.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import EasyFlow.example.EasyFlow.Entity.AgentEntity;

public interface AgentRepository extends JpaRepository<AgentEntity, Integer> {

}
