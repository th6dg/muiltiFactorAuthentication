package com.packages.demo.dto;


import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class UserTokenDTO {
    String username;
    List<String> roles;
    Long userId;
}
