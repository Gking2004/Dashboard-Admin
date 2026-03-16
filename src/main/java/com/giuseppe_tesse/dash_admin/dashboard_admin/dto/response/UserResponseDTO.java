package com.giuseppe_tesse.dash_admin.dashboard_admin.dto.response;

import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Role;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Address;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Phone;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserResponseDTO {
    private Long id;
    private String username;
    private String email;
    private Role role;
    private List<Address> addresses;
    private List<Phone> phones;
}
