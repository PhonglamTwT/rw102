package org.example.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Lecturer {
    private int lecturerId;
    private String fullName;
    private String email;
    private String department;
}
