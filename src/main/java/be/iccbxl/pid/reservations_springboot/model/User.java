package be.iccbxl.pid.reservations_springboot.model;


import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// @Getter/@Setter plutôt que @Data : avec la relation User <-> Role dans les deux sens,
// les equals/hashCode/toString générés par @Data tourneraient en boucle
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name="users")
public class User {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String login;

    @Column(nullable = false)
    private String password;

    private String firstname;
    private String lastname;

    @Column(unique = true, nullable = false)
    private String email;

    private String langue;

    private LocalDateTime created_at = LocalDateTime.now();

    // EAGER : les rôles sont lus à la connexion (Spring Security) et sur le profil
    @ManyToMany(mappedBy = "users", fetch = FetchType.EAGER)
    @Setter(lombok.AccessLevel.NONE)
    private Set<Role> roles = new LinkedHashSet<>();

    // Représentations réservées par l'utilisateur (table reservations)
    @ManyToMany(mappedBy = "users")
    @Setter(lombok.AccessLevel.NONE)
    private Set<Representation> representations = new LinkedHashSet<>();

    public User addRepresentation(Representation representation) {
        if (!this.representations.contains(representation)) {
            this.representations.add(representation);
            representation.addUser(this);
        }

        return this;
    }

    public User removeRepresentation(Representation representation) {
        if (this.representations.contains(representation)) {
            this.representations.remove(representation);
            representation.getUsers().remove(this);
        }

        return this;
    }

    public User addRole(Role role) {
        if (!this.roles.contains(role)) {
            this.roles.add(role);
            role.addUser(this);
        }

        return this;
    }

    public User removeRole(Role role) {
        if (this.roles.contains(role)) {
            this.roles.remove(role);
            role.getUsers().remove(this);
        }

        return this;
    }

    @Override
    public String toString() {
        return login + " (" + firstname + " " + lastname + ")";
    }
}
