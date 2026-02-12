package com.ms.user.service.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Collate;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {

    @Id
    @Column(name = "ID")
    private String userId;

    @Column(name = "Name")
    private String name;

    @Column(name = "Email")
    private String email;

    @Column(name = "Age")
    private int age;

    @Column(name = "About")
    private String about;

    @Transient
    private List<Rating> rating=new ArrayList<>();


}
