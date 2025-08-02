package com.example.JobPortal.Controller;

import com.example.JobPortal.Service.ProfileService;
import com.example.JobPortal.model.Profile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/profile")
public class ProfileController {

    @Autowired
    private ProfileService profileService;

    @GetMapping("/all")
    @PreAuthorize("hasAnyRole('ROLE_ADMIN', 'ROLE_EMPLOYER')")
    public List<Profile> getAllProfiles() {
        return profileService.getAllProfiles();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ROLE_JOBSEEKER', 'ROLE_ADMIN')")
    public Profile getProfileById(@PathVariable int id) {
        return profileService.getProfileById(id);
    }

    @PostMapping("/add")
    @PreAuthorize("hasAnyRole('ROLE_JOBSEEKER', 'ROLE_ADMIN')")
    public String addProfile(@RequestBody Profile profile) {
        return profileService.addProfile(profile);
    }

    @PutMapping("/update/{id}")
    @PreAuthorize("hasAnyRole('ROLE_JOBSEEKER', 'ROLE_ADMIN')")
    public Profile updateProfile(@PathVariable int id, @RequestBody Profile updatedProfile) {
        return profileService.updateProfile(id, updatedProfile);
    }

    @DeleteMapping("/del/{id}")
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    public String deleteProfile(@PathVariable int id) {
        return profileService.deleteProfile(id);
    }
}
