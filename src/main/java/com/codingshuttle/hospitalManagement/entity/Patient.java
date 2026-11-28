package com.codingshuttle.hospitalManagement.entity;

import com.codingshuttle.hospitalManagement.entity.type.BloodGroupType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@ToString
@Getter
@Setter
@Table(
        name = "patient",
        uniqueConstraints = {
//                @UniqueConstraint(name = "unique_patient_email", columnNames = {"email"}),
                @UniqueConstraint(name = "unique_patient_name_birthdate", columnNames = {"name", "birthDate"})
        },
        indexes = {
                @Index(name = "idx_patient_birth_date", columnList = "birthDate")
        }
)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Patient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 40)
    private String name;
    private String gender;
//@ToString.Exclude
//    private LocalDate birthDate;

//@Column(name = "birth_date")
    private LocalDate birthDate;

//    @Column(unique = true, nullable = false)
    private String email;



//    @OneToOne
//    @MapsId
//    private User user;

//    @CreationTimestamp
//    @Column(updatable = false)
//    private LocalDateTime createdAt;

    @Enumerated(EnumType.STRING)
    private BloodGroupType bloodGroup;

    @OneToOne(cascade = {CascadeType.ALL}, orphanRemoval = true)
    //@OneToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST}) // this will work during update time but we need to work if patient wants to remove his insurance they can remove easily so we use ALL.
    @JoinColumn(name = "patient_insurance_id") // owning side
    private Insurance insurance;

    //@OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true, fetch = FetchType.EAGER)

   @OneToMany(mappedBy = "patient", cascade = {CascadeType.REMOVE}, orphanRemoval = true, fetch = FetchType.EAGER)
  // @OneToMany(mappedBy = "patient",fetch = FetchType.EAGER)
   // @ToString.Exclude
   private List<Appointment> appointments  = new ArrayList<>();

}
