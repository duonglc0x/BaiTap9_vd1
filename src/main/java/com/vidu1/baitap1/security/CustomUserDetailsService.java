package com.vidu1.baitap1.security;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.vidu1.baitap1.entity.User;
import com.vidu1.baitap1.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository users;

    public CustomUserDetailsService(UserRepository users) {
        this.users = users;
    }

    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {
        User user = users.findByUsernameOrEmail(login, login)
            .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy username/email: " + login));
        return new CustomUserDetails(user.getId(), user.getUsername(), user.getEmail(),
            user.getPassword(), user.getFullName(), user.getImages(),
            user.getRole().getName(), user.isEnabled());
    }
}
