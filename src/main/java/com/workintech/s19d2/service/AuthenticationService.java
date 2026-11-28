package com.workintech.s19d2.service;

import com.workintech.s19d2.entity.Member;
import com.workintech.s19d2.entity.Role;
import com.workintech.s19d2.repository.MemberRepository;
import com.workintech.s19d2.repository.RoleRepository;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@AllArgsConstructor
@Service
public class AuthenticationService {
    private final MemberRepository memberRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public Member register(String email,String password){
        Optional<Member> registerMember = memberRepository.findByEmail(email);
        if(registerMember.isPresent()){
            throw new RuntimeException("Member is all ready register");
        }

        String encodedPassword = passwordEncoder.encode(password);

        List<Role> roles = new ArrayList<>();
        Optional<Role> registerRole = roleRepository.findByAuthority("USER");
        if(registerRole.isPresent()){
            roles.add(registerRole.get());
        }else{
            Role userRole = new Role();
            userRole.setAuthority("USER");
            roles.add(roleRepository.save(userRole));
        }

        Member member = new Member();
        member.setEmail(email);
        member.setPassword(encodedPassword);
        member.setRoles(roles);

        return memberRepository.save(member);
    }

}
