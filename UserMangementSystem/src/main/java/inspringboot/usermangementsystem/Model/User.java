package inspringboot.usermangementsystem.Model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class User {

    @Id
    @NotNull(message = "ID cannot be null")
    private Integer id;

    @NotEmpty(message = "name cannot be null")
    @Size(min = 4, message = "name must be more than 4 characters")
    private String name;

    @NotEmpty(message = "username cannot be null")
    @Size(min = 4, message = "username must be more than 4 characters")
    @Column(unique = true)
    private String username;

    @NotEmpty(message = "password cannot be null")
    private String password;

    @NotEmpty(message = "email cannot be null")
    @Email(message = "must be valid email")
    @Column(unique = true)
    private String email;

    @NotEmpty(message = "role cannot be null")
    @Pattern(regexp = "^(user|admin)$", message = "role must be user or admin only")
    private String role;

    @NotNull(message = "age cannot be null")
    private Integer age;
}
