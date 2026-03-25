package com.icesi.bu_app.model;

import java.sql.Date;
import java.util.List;
import java.util.Optional;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@Entity(name = "Users")
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer code;

    @Column(nullable = false, length = 100)
    private String name;
    @Column(nullable = false, unique = true, length = 100)
    private String email;
    @Column(nullable = false, length = 100)
    private String password;
    @Column(nullable = false, name = "date_of_birth")
    private Date birthDate;
    @Column(nullable = false)
    private String sex;

    @ManyToOne
    @JoinColumn(name = "role_id", nullable = false)
    private Role role;

    @ManyToOne
    @JoinColumn(name = "trainer_id")
    private User trainer;

    @OneToMany(mappedBy = "trainer")
    @JsonIgnore
    @ToString.Exclude
    private List<User> trainees;

    @OneToMany(mappedBy = "trainer")
    @JsonIgnore
    @ToString.Exclude
    private List<Alert> alertsAsTrainer;

    @OneToMany(mappedBy = "trainee")
    @JsonIgnore
    @ToString.Exclude
    private List<Alert> alertsAsTrainee;

    @OneToMany(mappedBy = "trainer")
    @JsonIgnore
    @ToString.Exclude
    private List<Routine> routinesAsTrainer;

    @OneToMany(mappedBy = "trainee")
    @JsonIgnore
    @ToString.Exclude
    private List<Routine> routinesAsTrainee;

    @OneToMany(mappedBy = "trainee")
    @JsonIgnore
    @ToString.Exclude
    private List<Exercise> exercises;

    @OneToMany(mappedBy = "trainer")
    @JsonIgnore
    @ToString.Exclude
    private List<Recommendation> recommendations;

    @OneToMany(mappedBy = "trainee")
    @JsonIgnore
    @ToString.Exclude
    private List<Progress> progresses;

    @OneToMany(mappedBy = "manager")
    @JsonIgnore
    @ToString.Exclude
    private List<Event> events;

    public Object getDateOfBirth() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getDateOfBirth'");
    }
}
