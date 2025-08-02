package com.example.JobPortal.Service;

import com.example.JobPortal.Repository.RoleRepository;
import com.example.JobPortal.Repository.UserRepository;
import com.example.JobPortal.model.Roles;
import com.example.JobPortal.model.User;
import com.example.JobPortal.model.UserDetailsDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepository roleRepository;

    public List<User> getMethod(){
        return userRepository.findAll();
    }

    public String addUser(UserDetailsDto userDetailsDto){
        User user = new User();
        user.setUserName(userDetailsDto.getUserName());
        user.setEmail(userDetailsDto.getEmail());
        user.setPassword(userDetailsDto.getPassword());

        Set<Roles> roles = new HashSet<>();
        for(String roleName: userDetailsDto.getRoleName()){
            Roles role = roleRepository.findByRoleName(roleName)
                    .orElseThrow(()->new RuntimeException("User not found" + roleName));
            roles.add(role);
        }
        user.setRoles(roles);
        userRepository.save(user);
        return "User added Successfully";
    }

    public User getUserById(int userID) {
        return userRepository.findById(userID).orElse(new User());
    }


    public String updateUserById(int userID, UserDetailsDto userDetailsDto) {
        User user = userRepository.findById(userID).orElseThrow(()-> new RuntimeException("No Such User Found"));
        user.setUserName(userDetailsDto.getUserName());
        user.setEmail(userDetailsDto.getEmail());
        user.setPassword(userDetailsDto.getPassword());

        Set<Roles> roles = new HashSet<>();
        for(String roleName: userDetailsDto.getRoleName()){
            Roles role = roleRepository.findByRoleName(roleName)
                    .orElseThrow(()->new RuntimeException("User not found" + roleName));
            roles.add(role);
        }
        user.setRoles(roles);

        userRepository.save(user);
        return "User Updated Successfully";
    }

    public String deleteUserById(int userID) {
        userRepository.deleteById(userID);
        return "User deleted Successfully";
    }
}
