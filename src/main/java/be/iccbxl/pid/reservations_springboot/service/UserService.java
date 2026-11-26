package be.iccbxl.pid.reservations_springboot.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import be.iccbxl.pid.reservations_springboot.dto.UserProfileDto;
import be.iccbxl.pid.reservations_springboot.dto.UserRegistrationDto;
import be.iccbxl.pid.reservations_springboot.model.Representation;
import be.iccbxl.pid.reservations_springboot.model.Role;
import be.iccbxl.pid.reservations_springboot.model.User;
import be.iccbxl.pid.reservations_springboot.repository.RoleRepository;
import be.iccbxl.pid.reservations_springboot.repository.UserRepository;


@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private RoleRepository roleRepository;
    
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        
        userRepository.findAll().forEach(users::add);
        
        return users;
    }
    
    public User getUser(long id) {
        return userRepository.findById(id);
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
 
    public boolean isLoginAndEmailAvailable(String login, String email) {
        return !userRepository.existsByLogin(login) && !userRepository.existsByEmail(email);
    }

    @Transactional
    public void registerFromDto(UserRegistrationDto dto) {
        User user = new User();
        user.setFirstname(dto.getFirstname());
        user.setLastname(dto.getLastname());
        user.setLogin(dto.getLogin());
        user.setEmail(dto.getEmail());
        user.setLangue(dto.getLangue());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        userRepository.save(user);

        // Tout nouvel inscrit reçoit le rôle "member" (table user_role)
        roleRepository.findByRole("member").addUser(user);
    }
 
    public void updateUser(long id, User user) {
        userRepository.save(user);
    }

        public void updateUserFromDto(UserProfileDto dto) {
        User user = userRepository.findById(dto.getId())
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable"));

        user.setFirstname(dto.getFirstname());
        user.setLastname(dto.getLastname());
        user.setEmail(dto.getEmail());
        user.setLangue(dto.getLangue());

        // Si un nouveau mot de passe est fourni et validé
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        userRepository.save(user);
    }

 
    @Transactional
    public void deleteUser(long id) {
        delete(userRepository.findById(id));
    }

    @Transactional
    public void deleteByLogin(String login) {
        delete(userRepository.findByLogin(login));
    }

    // Retirer d'abord ses rôles et ses réservations (clés étrangères ON DELETE RESTRICT),
    // puis supprimer l'utilisateur
    private void delete(User user) {
        if (user == null) {
            return;
        }

        for (Role role : new ArrayList<>(user.getRoles())) {
            role.removeUser(user);
        }

        for (Representation representation : new ArrayList<>(user.getRepresentations())) {
            representation.removeUser(user);
        }

        userRepository.delete(user);
    }

}


