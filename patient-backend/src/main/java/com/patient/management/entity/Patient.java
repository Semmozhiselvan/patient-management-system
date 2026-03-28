package com.patient.management.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

/**
 * =============================================
 * PATIENT ENTITY (Model / Table Definition)
 * =============================================
 *
 * @Entity   → Tells JPA "this class = a database table"
 *             (Indha class oru database table-aa represent pannum)
 *
 * @Table    → Specifies the actual table name in MySQL
 *             (MySQL-la table name enna-nu sollidhu)
 *
 * @Id       → Marks the primary key
 *             (Primary key endha field-nu mark pannum)
 *
 * @GeneratedValue(strategy = GenerationType.IDENTITY)
 *           → Auto-increment the ID (MySQL handles it)
 *             (ID auto-vaa increase aagum, naama set panna vendaam)
 *
 * @Column   → Maps this field to a specific column in the table
 *             (Field-a table column-kku map pannum)
 *
 * LOMBOK ANNOTATIONS:
 * @Data        → Generates getters, setters, toString, equals, hashCode
 * @NoArgsConstructor  → Empty constructor
 * @AllArgsConstructor → Constructor with all fields
 *
 * 💡 Interview Tip: Entity class = Database Table representation in Java.
 *    Each object = one row in the table.
 */
@Entity
@Table(name = "patients", indexes = {
        @Index(name = "idx_patient_name", columnList = "first_name, last_name"),
        @Index(name = "idx_patient_phone", columnList = "phone"),
        @Index(name = "idx_patient_email", columnList = "email")
})
public class Patient {

    public Patient() {}

    public Patient(Long id, String firstName, String lastName, int age, String gender, String phone, String email, String address) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 50, message = "First name must be 2-50 characters")
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank(message = "Last name is required")
    @Size(min = 1, max = 50, message = "Last name must be 1-50 characters")
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @Min(value = 0, message = "Age must be positive")
    @Max(value = 150, message = "Age must be less than 150")
    @Column(nullable = false)
    private int age;

    @NotBlank(message = "Gender is required")
    @Column(nullable = false)
    private String gender;

    @NotBlank(message = "Phone number is required")
    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    @Column(nullable = false, unique = true)
    private String phone;

    @Email(message = "Email should be valid")
    @Column(unique = true)
    private String email;

    @Size(max = 200, message = "Address must be under 200 characters")
    private String address;

    public Long getId() { return id; }
public void setId(Long id) { this.id = id; }

public String getFirstName() { return firstName; }
public void setFirstName(String firstName) { this.firstName = firstName; }

public String getLastName() { return lastName; }
public void setLastName(String lastName) { this.lastName = lastName; }

public int getAge() { return age; }
public void setAge(int age) { this.age = age; }

public String getGender() { return gender; }
public void setGender(String gender) { this.gender = gender; }

public String getPhone() { return phone; }
public void setPhone(String phone) { this.phone = phone; }

public String getEmail() { return email; }
public void setEmail(String email) { this.email = email; }

public String getAddress() { return address; }
public void setAddress(String address) { this.address = address; }

}
