package com.giuseppe_tesse.dash_admin.dashboard_admin.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;

import com.giuseppe_tesse.dash_admin.dashboard_admin.service.UserService;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.Role;
import com.giuseppe_tesse.dash_admin.dashboard_admin.entity.UserEntity;
import com.giuseppe_tesse.dash_admin.dashboard_admin.dto.request.UserRequestDTO;
import com.giuseppe_tesse.dash_admin.dashboard_admin.dto.response.UserResponseDTO;
import com.giuseppe_tesse.dash_admin.dashboard_admin.dto.mapper.UserDTOMapper;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/users")
@Tag(name = "User API", description = "API REST per la gestione degli utenti")
@Slf4j
public class UserController {
    
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @Operation(summary = "Lista utenti paginata",
               description = "Supporta paginazione e sorting via query params: page, size, sort")
    public Page<UserResponseDTO> getAllUsers(@PageableDefault(size = 10, sort = "username") Pageable pageable) {
        log.info("GET /api/users - page={}, size={}", pageable.getPageNumber(), pageable.getPageSize());
        return userService.getAll(pageable).map(UserDTOMapper::toResponseDTO);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Recupera utente per ID",
               description = "Restituisce un singolo utente cercandolo tramite il suo identificativo univoco")
    public UserResponseDTO getById(@PathVariable Long id) {
        log.info("GET /api/users/{} - Recupero utente per ID", id);
        return UserDTOMapper.toResponseDTO(userService.getById(id));
    }

    @PostMapping
    @Operation(summary = "Crea un nuovo utente",
               description = "Salva un nuovo utente nel database")
    public UserResponseDTO save(@RequestBody UserRequestDTO dto) {
        log.info("POST /api/users - Creazione nuovo utente");
        UserEntity user = UserDTOMapper.toEntity(dto);
        return UserDTOMapper.toResponseDTO(userService.save(user));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina utente per ID",
               description = "Rimuove permanentemente un utente dal sistema tramite il suo ID")
    public void delete(@PathVariable Long id) {
        log.info("DELETE /api/users/{} - Eliminazione utente per ID", id);
        userService.deleteById(id);
    }

    @GetMapping("/count")
    @Operation(summary = "Conteggio utenti",
               description = "Restituisce il numero totale di utenti registrati")
    public long count() {
        log.info("GET /api/users/count - Conteggio totale utenti");
        return userService.count();
    }

    @GetMapping("/exists/{id}")
    @Operation(summary = "Verifica esistenza utente",
               description = "Controlla se un utente esiste dato il suo ID")
    public boolean existsById(@PathVariable Long id) {
        log.info("GET /api/users/exists/{} - Verifica esistenza utente per ID", id);
        return userService.existsById(id);
    }

    @GetMapping("/username/{username}")
    @Operation(summary = "Recupera utente per username",
               description = "Cerca un utente specifico tramite il suo nome utente")
    public UserResponseDTO getByUsername(@PathVariable String username) {
        log.info("GET /api/users/username/{} - Recupero utente per username", username);
        return UserDTOMapper.toResponseDTO(userService.getByUsername(username));
    }

    @GetMapping("/email/{email}")
    @Operation(summary = "Recupera utente per email",
               description = "Cerca un utente specifico tramite il suo indirizzo email")
    public UserResponseDTO getByEmail(@PathVariable String email) {
        log.info("GET /api/users/email/{} - Recupero utente per email", email);
        return UserDTOMapper.toResponseDTO(userService.getByEmail(email));
    }

    @GetMapping("/role/{role}")
    @Operation(summary = "Recupera utente per ruolo",
               description = "Cerca un utente in base al ruolo assegnato")
    public UserResponseDTO getByRole(@PathVariable Role role) {
        log.info("GET /api/users/role/{} - Recupero utente per ruolo", role);
        return UserDTOMapper.toResponseDTO(userService.getByRole(role));
    }

    @GetMapping("/search")
    @Operation(summary = "Ricerca utenti",
               description = "Effettua una ricerca testuale tra gli utenti con supporto alla paginazione")
    public Page<UserResponseDTO> search(@RequestParam String query, @PageableDefault(size = 10, sort = "username") Pageable pageable) {
        log.info("GET /api/users/search - Ricerca utenti con query '{}', page={}, size={}", query, pageable.getPageNumber(), pageable.getPageSize());
        return userService.search(query, pageable).map(UserDTOMapper::toResponseDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Aggiorna utente",
               description = "Modifica le informazioni di un utente esistente")
    public UserResponseDTO update(@PathVariable Long id, @RequestBody UserRequestDTO dto) {
        log.info("PUT /api/users/{} - Aggiornamento utente", id);
        UserEntity updateData = UserDTOMapper.toEntity(dto);
        return UserDTOMapper.toResponseDTO(userService.update(id, updateData));
    }

    @GetMapping("/login")
    @Operation(summary = "Login utente",
               description = "Effettua il login di un utente")
    public UserResponseDTO login(@RequestParam String username, @RequestParam String password) {
        log.info("GET /api/users/login - Login utente");
        return UserDTOMapper.toResponseDTO(userService.login(username, password));
    }

    

}
