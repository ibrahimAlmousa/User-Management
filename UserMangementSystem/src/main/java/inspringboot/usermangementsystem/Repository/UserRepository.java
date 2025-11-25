package inspringboot.usermangementsystem.Repository;

import inspringboot.usermangementsystem.Model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    User findUserById(Integer id);

    User findUserByEmail(String email);

    @Query("select u from User u where u.role = :role")
    List<User> findUserWithSpecificRole(String role);

    @Query("select u from User u where u.age>=:age ")
    List<User> findUserByAgeOrAbove(Integer age);
}
