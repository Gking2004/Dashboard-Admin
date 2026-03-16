package com.giuseppe_tesse.dash_admin.dashboard_admin;

import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.UserEntity;
import com.giuseppe_tesse.dash_admin.dashboard_admin.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class DashboardAdminApplicationTests {

    @Autowired
    private UserRepository userRepository;

    @Test
    void contextLoads() {
        assertNotNull(userRepository);
    }

    @Test
    void testDataLoaderPopulation() {
        long count = userRepository.count();
        assertTrue(count >= 2, "Database should contain at least 2 users from DataLoader");
    }

    @Test
    void testFindAdminUser() {
        Optional<UserEntity> admin = userRepository.findByUsername("admin");
        assertTrue(admin.isPresent());
        assertEquals("admin@example.com", admin.get().getEmail());
    }
}
