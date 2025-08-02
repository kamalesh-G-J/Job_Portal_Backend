package com.example.JobPortal.Service;

import com.example.JobPortal.Repository.ProfileRepository;
import com.example.JobPortal.model.Profile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProfileService {

    @Autowired
    private ProfileRepository profileRepository;

    public List<Profile> getAllProfiles() {
        return profileRepository.findAll();
    }

    public Profile getProfileById(int id) {
        return profileRepository.findById(id).orElseThrow(()->new RuntimeException("No Such Profile_ID Found"));
    }

    public String addProfile(Profile profile) {
        profileRepository.save(profile);
        return "Profile added successfully!";
    }

    public Profile updateProfile(int id, Profile updatedProfile) {
        Profile profile = profileRepository.findById(id).orElseThrow(()->new RuntimeException("Not such Profile Found"));
            profile.setName(updatedProfile.getName());
            profile.setEducation(updatedProfile.getEducation());
            profile.setPhoneNumber(updatedProfile.getPhoneNumber());
            profile.setAddress(updatedProfile.getAddress());
            profile.setExperience(updatedProfile.getExperience());
            profile.setResumeUrl(updatedProfile.getResumeUrl());
            profile.setSkills(updatedProfile.getSkills());

            return profileRepository.save(profile);
    }

    public String deleteProfile(int id) {
        profileRepository.deleteById(id);
        return "Profile deleted successfully!";
    }
}
