package bf.mlk.ebnsp.users.repository;

import bf.mlk.ebnsp.users.model.Admin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AdminRepository extends JpaRepository<Admin, Long> {
}
