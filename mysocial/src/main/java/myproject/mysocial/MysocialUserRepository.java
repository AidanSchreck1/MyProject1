package myproject.mysocial;

import org.springframework.data.jpa.repository.JpaRepository;

public interface MysocialUserRepository extends JpaRepository<MysocialUser, Long> {
    // You can add custom query methods here if needed
    
}
