package com.vti.testing_system.entity;

import com.vti.testing_system.enums.PositionName;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "position")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Position {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "position_id")
    private Integer id;

    @Enumerated(EnumType.STRING)
    @Column(name = "position_name", nullable = false, unique = true)
    private PositionName name;
}