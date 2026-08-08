package EasyFlow.example.EasyFlow.Repository;

import java.util.UUID;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import EasyFlow.example.EasyFlow.Entity.TicketEntity;

public interface TicketRepository extends JpaRepository<TicketEntity ,UUID>{
  List<TicketEntity> findByStatus(String status);
}