package be.iccbxl.pid.reservations_springboot.model;

import java.time.LocalDateTime;
import java.util.LinkedHashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "representations")
public class Representation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "show_id", nullable = false)
    private Show show;

    /**
     * Date et heure de la représentation
     * (appelée "when" dans le document : mot réservé en SQL, d'où "schedule")
     */
    private LocalDateTime schedule;

    /**
     * Lieu de prestation de la représentation
     */
    @ManyToOne
    @JoinColumn(name = "location_id", nullable = true)
    private Location location;

    /**
     * Utilisateurs ayant réservé cette représentation (table reservations)
     * Set et non List : avec une List, Hibernate effacerait puis recréerait toutes les réservations
     * de la représentation à chaque changement, en perdant leur nombre de places.
     */
    @ManyToMany
    @JoinTable(
        name = "reservations",
        joinColumns = @JoinColumn(name = "representation_id"),
        inverseJoinColumns = @JoinColumn(name = "user_id"))
    private Set<User> users = new LinkedHashSet<>();

    public Representation() {}

    public Representation(Show show, LocalDateTime schedule, Location location) {
        this.setShow(show);
        this.schedule = schedule;
        this.setLocation(location);
    }

    public Long getId() {
        return id;
    }

    public Show getShow() {
        return show;
    }

    public void setShow(Show show) {
        if (this.show == show) {
            return;
        }

        Show ancien = this.show;
        this.show = show;

        if (ancien != null) {
            ancien.removeRepresentation(this);
        }
        if (show != null) {
            show.addRepresentation(this);
        }
    }

    public LocalDateTime getSchedule() {
        return schedule;
    }

    public void setSchedule(LocalDateTime schedule) {
        this.schedule = schedule;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        if (this.location == location) {
            return;
        }

        Location ancien = this.location;
        this.location = location;

        if (ancien != null) {
            ancien.removeRepresentation(this);
        }
        if (location != null) {
            location.addRepresentation(this);
        }
    }

    public Set<User> getUsers() {
        return users;
    }

    public Representation addUser(User user) {
        if (!this.users.contains(user)) {
            this.users.add(user);
            user.addRepresentation(this);
        }

        return this;
    }

    public Representation removeUser(User user) {
        if (this.users.contains(user)) {
            this.users.remove(user);
            user.getRepresentations().remove(this);
        }

        return this;
    }

    @Override
    public String toString() {
        return "Representation [id=" + id + ", show=" + show + ", schedule=" + schedule
            + ", location=" + location + "]";
    }
}
