package com.giuseppe_tesse.dash_admin.dashboard_admin.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.UserEntity;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Role;
import java.util.Optional;


// Anche lasciando questa interfaccia VUOTA, Spring Data + Hibernate genera a runtime
// l'implementazione di tutti i metodi ereditati da JpaRepository:
// save(), findById(), findAll(), deleteById(), count(), existsById(), findAll(Pageable), ...
// Tutto il CRUD + paginazione + sorting gratis, zero boilerplate.

@Repository
public interface UserRepository extends JpaRepository<UserEntity, Long> {  
    

    Optional<UserEntity> findByUsername(String username);

    Optional<UserEntity> findByEmail(String email);

    Optional<UserEntity> findByRole(Role role);

    @Query("SELECT u FROM UserEntity u WHERE u.username LIKE %:query% OR u.email LIKE %:query% OR CAST(u.role AS string) LIKE %:query%")
    Page<UserEntity> search(@Param("query") String query, Pageable pageable);

}
 