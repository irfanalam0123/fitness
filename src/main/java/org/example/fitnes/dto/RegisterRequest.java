package org.example.fitnes.dto;

import lombok.*;
import org.example.fitnes.model.UserRole;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RegisterRequest {
    private String email;
    private String password;
    private  String firstName;
    private String lastName;
    private UserRole role;

    public static class UserResponse {
    }
}
