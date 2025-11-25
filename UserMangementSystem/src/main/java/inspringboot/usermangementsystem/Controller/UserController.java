package inspringboot.usermangementsystem.Controller;

import inspringboot.usermangementsystem.ApiResponse.ApiResponse;
import inspringboot.usermangementsystem.Model.User;
import inspringboot.usermangementsystem.Service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getAllUsers() {
        return ResponseEntity.status(200).body(userService.getAllUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors) {
        if (errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        userService.addUser(user);
        return ResponseEntity.status(201).body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody @Valid User user, Errors errors) {

        if (errors.hasErrors())
            return ResponseEntity.status(400).body(new ApiResponse(errors.getFieldError().getDefaultMessage()));

        if (!userService.updateUser(id, user))
            return ResponseEntity.status(404).body(new ApiResponse("User not found"));

        return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        if (!userService.deleteUser(id))
            return ResponseEntity.status(404).body(new ApiResponse("User not found"));

        return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
    }

    @GetMapping("/check")
    public ResponseEntity<?> checkCredentials(@RequestBody String email, @RequestBody String password) {

        boolean ok = userService.checkCredentials(email, password);
        if (!ok)
            return ResponseEntity.status(400).body(new ApiResponse("Invalid username or password"));

        return ResponseEntity.status(200).body(new ApiResponse("Credentials correct"));
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
        User user = userService.getUserByEmail(email);
        if (user == null)
            return ResponseEntity.status(404).body(new ApiResponse("User not found"));

        return ResponseEntity.status(200).body(user);
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<?> getUserByRole(@PathVariable String role) {
        return ResponseEntity.status(200).body(userService.getUsersByRole(role));
    }

    @GetMapping("/age/{age}")
    public ResponseEntity<?> getUserByAge(@PathVariable Integer age) {
        return ResponseEntity.status(200).body(userService.getUsersByAgeOrAbove(age));
    }
}
