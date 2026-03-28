package com.patient.management.dto;


/**
 * =============================================
 * PATIENT DTO (Data Transfer Object)
 * =============================================
 *
 * Used to transfer data between frontend and backend
 * without exposing the internal Entity model or sensitive data.
 *
 * Tanglish: Database Entity-ya namma directly browser-kku anuppakoodadhu.
 * DTO use panni thevaiyana fields mattum anuppuvom. Idhu performance improve pannum.
 *
 * 💡 Interview Tip: DTOs prevent exposing your database schema and reduce payload size.
 */
public class PatientDTO {
    private Long id;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;
    private String phone;
    private String email;
    private String address;

    public PatientDTO() {}

    public PatientDTO(Long id, String firstName, String lastName, int age, String gender, String phone, String email, String address) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
        this.email = email;
        this.address = address;
    }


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
