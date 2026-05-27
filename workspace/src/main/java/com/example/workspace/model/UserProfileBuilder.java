package com.example.workspace.model;


import org.springframework.util.StringUtils;
public class UserProfileBuilder {


  private String name;
  private String email;
  private int age;
  private String address;
  private String phoneNumber;
  private String bio;

  public UserProfileBuilder name(String name){
    this.name = name;
    return this;
  }
  public UserProfileBuilder email(String email){
    this.email = email;
    return this;
  }
  public UserProfileBuilder age(int age){
    this.age = age;
    return this;
  }
  public UserProfileBuilder address(String address){
    this.address = address;
    return this;
  }
  public UserProfileBuilder phoneNumber(String phoneNumber){
    this.phoneNumber = phoneNumber;
    return this;
  }
  public UserProfileBuilder bio(String bio){
    this.bio = bio;
    return this;
  }


  public UserProfile build(){
    validateUserProfile();
    return new UserProfile(
        name,
        email,
        age,
        address,
        phoneNumber,
        bio
    );
  }

  private void validateUserProfile() {

    String missingMandatoryField = null;
    if (!StringUtils.hasText(this.name)) {
      missingMandatoryField = "name";
    } else if (!StringUtils.hasText(this.email)){
      missingMandatoryField = "email";
    } else if (this.age == 0){
      missingMandatoryField = "age";
    }

    if (StringUtils.hasText(missingMandatoryField)){
      throw new IllegalStateException(String.format("%s is a mandatory field", missingMandatoryField));
    }

  }
}
