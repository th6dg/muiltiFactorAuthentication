package com.packages.demo.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserTotpDTO {
    private String username;
    private String totpToken;
}
