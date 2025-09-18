package com.packages.demo.libs.constant;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.ArrayList;
import java.util.List;

public enum RoleEnum {

    ADMIN,
    USER,
    MANAGEMENT_TOKEN;

    public String getValue() {
        return this.name();
    }

    public static RoleEnum getRole(String value) {
        for (RoleEnum role : RoleEnum.values()) {
            if (role.getValue().equals(value)) {
                return role;
            }
        }
        return null;
    }

    public static List<GrantedAuthority> getAuthorities(List<String> roleTypes) {
        List<GrantedAuthority> authorities = new ArrayList<>();
        for (String roleType : roleTypes) {
            authorities.add(new SimpleGrantedAuthority(roleType));
        }
        return authorities;
    }

    public static List<RoleEnum> groupAdmin() {
        List<RoleEnum> roles = new ArrayList<>();
        roles.add(ADMIN);
        return roles;
    }

    public static List<RoleEnum> groupUser() {
        List<RoleEnum> roles = new ArrayList<>();
        roles.add(USER);
        return roles;
    }

    public static boolean isAdmin(List<String> roleTypes) {
        if (roleTypes == null || roleTypes.isEmpty()) return false;
        return roleTypes.stream().anyMatch(role -> groupAdmin().contains(getRole(role)));
    }

    public static boolean isUser(List<String> roleTypes) {
        if (roleTypes == null || roleTypes.isEmpty()) return false;
        return roleTypes.stream().anyMatch(role -> groupUser().contains(getRole(role)));
    }
}

