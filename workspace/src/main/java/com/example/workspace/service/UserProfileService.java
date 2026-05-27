package com.example.workspace.service;

import org.springframework.stereotype.Service;

import com.example.workspace.model.UserProfile;
import com.example.workspace.model.UserProfileBuilder;

/**
 * Creates and manages user profiles.
 */
@Service
public class UserProfileService {

  /**
   * Creates a minimal profile with only required fields.
   */
  public UserProfile createBasicProfile(String name, String email, int age) {
    UserProfileBuilder userProfileBuilder = new UserProfileBuilder();
    return userProfileBuilder.name(name).email(email).age(age).build();
  }

  /**
   * Creates a profile with contact details but no biography.
   */
  public UserProfile createProfileWithContact(String name, String email, int age,
      String address, String phoneNumber) {
    UserProfileBuilder userProfileBuilder = new UserProfileBuilder();
    return userProfileBuilder.name(name).email(email).age(age).address(address).phoneNumber(phoneNumber).build();

  }

  /**
   * Creates a complete profile with all fields.
   */
  public UserProfile createFullProfile(String name, String email, int age,
      String address, String phoneNumber, String bio) {
    UserProfileBuilder userProfileBuilder = new UserProfileBuilder();
    return userProfileBuilder.name(name).email(email).age(age).address(address).phoneNumber(phoneNumber).bio(
        bio).build();
  }
}
