package com.giuseppe_tesse.dash_admin.dashboard_admin.dto.request;

import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Role;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Address;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Phone;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {

    @NotBlank(message = "Username è obbligatorio")
    @Size(min = 3, max = 50, message = "Username deve essere tra 3 e 50 caratteri")
    private String username;

    @NotBlank(message = "Email è obbligatoria")
    @Email(message = "Email non valida")
    private String email;

    @NotBlank(message = "Password è obbligatoria")
    @Size(min = 6, max = 100, message = "Password deve essere tra 6 e 100 caratteri")
    private String password;

    @NotNull(message = "Ruolo è obbligatorio")
    private Role role;

    private Address address;
    private Phone phone;
}
