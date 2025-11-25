package inspringboot.usermangementsystem.Service;

import inspringboot.usermangementsystem.Model.User;
import inspringboot.usermangementsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public boolean updateUser(Integer id, User updatedUser) {
        User oldUser = userRepository.findUserById(id);
        if (oldUser == null) return false;

        oldUser.setName(updatedUser.getName());
        oldUser.setUsername(updatedUser.getUsername());
        oldUser.setPassword(updatedUser.getPassword());
        oldUser.setEmail(updatedUser.getEmail());
        oldUser.setRole(updatedUser.getRole());
        oldUser.setAge(updatedUser.getAge());

        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id) {
        User user = userRepository.findUserById(id);
        if (user == null) return false;
        userRepository.delete(user);
        return true;
    }

    public boolean checkCredentials(String username, String password) {
        User user = userRepository.findUserByEmail(username);
        if (user == null)
            return false;

        return user.getPassword().equals(password);
    }

    public User getUserByEmail(String email) {
        return userRepository.findUserByEmail(email);
    }

    public List<User> getUsersByRole(String role) {
        return userRepository.findUserWithSpecificRole(role);
    }

    public List<User> getUsersByAgeOrAbove(Integer age) {
        return userRepository.findUserByAgeOrAbove(age);
    }
}
