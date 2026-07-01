package hr.tvz.tourneyhub.tourneyhubapp.repository;

import hr.tvz.tourneyhub.tourneyhubapp.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<AppUser, Long> {
    AppUser findByUsername(String username);
}
