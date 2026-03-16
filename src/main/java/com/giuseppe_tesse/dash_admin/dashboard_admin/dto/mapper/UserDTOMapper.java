package com.giuseppe_tesse.dash_admin.dashboard_admin.dto.mapper;

import com.giuseppe_tesse.dash_admin.dashboard_admin.dto.request.UserRequestDTO;
import com.giuseppe_tesse.dash_admin.dashboard_admin.dto.response.UserResponseDTO;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.UserEntity;

public class UserDTOMapper {

    // ==================== REQUEST DTO → ENTITY ====================
    
    /**
     * Converte UserRequestDTO in User entity
     * 
     * @param dto UserRequestDTO con i dati della richiesta
     * @return User entity (senza ID, sarà generato dal DB)
     */

    public static UserEntity toEntity(UserRequestDTO dto) {
        if(dto == null) {
            return null;
        }
        UserEntity user = UserEntity.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(dto.getPassword())
                .role(dto.getRole())
                .build();
        if (dto.getAddress() != null) {
            user.addAddress(dto.getAddress());
        }
        if (dto.getPhone() != null) {
            user.addPhone(dto.getPhone());
        }
        return user;
    }
    
    // ==================== ENTITY → RESPONSE DTO ====================
    
    /**
     * Converte User entity in UserResponseDTO
     * 
     * @param entity User entity con i dati dell'utente
     * @return UserResponseDTO con i dati dell'utente
     */
    public static UserResponseDTO toResponseDTO(UserEntity entity) {
        if(entity == null) {
            return null;
        }
        return UserResponseDTO.builder()
                .id(entity.getId())
                .username(entity.getUsername())
                .email(entity.getEmail())
                .role(entity.getRole())
                .addresses(entity.getAddresses())
                .phones(entity.getPhones())
                .build();
    }

    /*
        previene instanzione
    */

    private UserDTOMapper() {
        throw new IllegalStateException("Utility class");
    }
}
