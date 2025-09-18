package com.packages.demo.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class RegisterDTO {
    private String username;
    private String password;
    private List<String> role;
}
