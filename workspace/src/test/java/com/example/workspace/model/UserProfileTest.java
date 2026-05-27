package com.example.workspace.model;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class UserProfileTest {

  @Test
  void basicProfileHasRequiredFields() {
    UserProfileBuilder userProfileBuilder = new UserProfileBuilder();

    UserProfile profile = userProfileBuilder.name("Alice").email("alice@example.com").age(28).build();

    assertThat(profile.getName()).isEqualTo("Alice");
    assertThat(profile.getEmail()).isEqualTo("alice@example.com");
    assertThat(profile.getAge()).isEqualTo(28);
    assertThat(profile.getAddress()).isNull();
    assertThat(profile.getPhoneNumber()).isNull();
    assertThat(profile.getBio()).isNull();
  }

  @Test
  void fullProfileHasAllFields() {
    UserProfileBuilder userProfileBuilder = new UserProfileBuilder();
    UserProfile profile = userProfileBuilder.name("Bob").email("bob@example.com").age(35).address(
        "456 Oak Ave").phoneNumber("+1234567890").bio("Backend developer").build();
    assertThat(profile.getAddress()).isEqualTo("456 Oak Ave");
    assertThat(profile.getPhoneNumber()).isEqualTo("+1234567890");
    assertThat(profile.getBio()).isEqualTo("Backend developer");
  }
}
