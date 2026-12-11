package com.vti.testing_system.dto;

import com.vti.testing_system.entity.Account;
import com.vti.testing_system.entity.Department;
import com.vti.testing_system.entity.Position;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AccountDTO {// nơi chứa các trường liên quan đến account được show ra
    private Integer id;
    private String email;
    private String fullName;
    private String username;

    private String departmentName;
    private String positionName;

    public AccountDTO(Account account) {
        this.id = account.getId();
        this.username = account.getUsername();
        this.fullName = account.getFullName();
        this.email = account.getEmail();
        if (Objects.nonNull(account.getDepartment())) {
            this.departmentName = account.getDepartment().getName();
        }
        if (Objects.nonNull(account.getPosition())) {
            this.positionName = account.getPosition().getName().toString();
        }
    }
}
