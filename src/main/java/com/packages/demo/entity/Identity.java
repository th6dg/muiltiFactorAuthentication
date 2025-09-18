package com.packages.demo.entity;

import jakarta.persistence.*;
import lombok.*;
import org.springframework.stereotype.Service;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "identities")
@Entity
public class Identity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "login_id")
    String loginId;
    @Column(name = "password")
    String password;
}
