package web_registration_system_with_passport.web_registration_system_with_passport.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import web_registration_system_with_passport.web_registration_system_with_passport.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
