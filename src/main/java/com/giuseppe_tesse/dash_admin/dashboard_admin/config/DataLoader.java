package com.giuseppe_tesse.dash_admin.dashboard_admin.config;

import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.*;
import com.giuseppe_tesse.dash_admin.dashboard_admin.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserService userService;

    @Override
    public void run(String... args) throws Exception {
        if (userService.count() == 0) {
            Address adminAddress = Address.builder()
                    .street("Via Roma 1")
                    .city("Roma")
                    .state("RM")
                    .zipCode("00100")
                    .country("Italy")
                    .build();

            Phone adminPhone = Phone.builder()
                    .areaCode("+39")
                    .number("123456789")
                    .build();

            UserEntity admin = UserEntity.builder()
                    .username("admin")
                    .password("admin123")
                    .email("admin@example.com")
                    .role(Role.ADMIN)
                    .birthday(LocalDate.of(1990, 1, 1))
                    .build();
            admin.addAddress(adminAddress);
            admin.addPhone(adminPhone);
            
            Address userAddress = Address.builder()
                    .street("Corso Vittorio 10")
                    .city("Milano")
                    .state("MI")
                    .zipCode("20100")
                    .country("Italy")
                    .build();

            Phone userPhone = Phone.builder()
                    .areaCode("+39")
                    .number("987654321")
                    .build();

            UserEntity user = UserEntity.builder()
                    .username("user")
                    .password("user123")
                    .email("user@example.com")
                    .role(Role.USER)
                    .birthday(LocalDate.of(1995, 5, 15))
                    .build();
            user.addAddress(userAddress);
            user.addPhone(userPhone);

            userService.save(admin);
            userService.save(user);
        }
    }
}
