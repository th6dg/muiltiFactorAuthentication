package com.packages.demo.service;

import com.packages.demo.annotation.ClassInfo;
import com.packages.demo.entity.Identity;
import com.packages.demo.entity.Role;
import com.packages.demo.repository.LoginRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@ClassInfo(
        nameClass = "Login Service",
        actionClass = "Verify username, password, role, TOTP" +
                    "generate jwt token")
@Service
@AllArgsConstructor
public class LoginService {
    private final LoginRepository loginRepository;
    public Identity findUserbyUserName(String username) {
        return loginRepository.findUserByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Not found with username: "+username));
    }

    public Boolean comparePassword(String requestPassword, String password) {
        /*
         * .equals() là phương thức so sánh nội dung (value) của object,
         * khác với == vốn chỉ so sánh tham chiếu (reference).
         */
        return password.equals(requestPassword);
    }

    public List<String> findRoleByUsername(String username) {
        return loginRepository.findRoleByUsername(username);
    }

    public Long findIdentityIdByUsername(String username) {
        return loginRepository.findIdByUsername(username);
    }
}
