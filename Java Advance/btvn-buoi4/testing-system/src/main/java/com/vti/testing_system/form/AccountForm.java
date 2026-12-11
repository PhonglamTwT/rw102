package com.vti.testing_system.form;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountForm {
    private String username;
    private String fullName;
    private String email;
    private Integer departmentId;
    private Integer positionId;
}
