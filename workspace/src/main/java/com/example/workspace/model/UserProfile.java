package com.example.workspace.model;

/**
 * Represents a user profile in the system.
 */
public class UserProfile {

    private final String name;
    private final String email;
    private final int age;
    private final String address;
    private final String phoneNumber;
    private final String bio;

    /**
     * Creates a user profile. Pass null for any optional field that is not available.
     *
     * @param name        required — display name
     * @param email       required — contact email
     * @param age         required — user age
     * @param address     optional — mailing address
     * @param phoneNumber optional — contact phone number
     * @param bio         optional — short user biography
     */
     UserProfile(String name, String email, int age,
                       String address, String phoneNumber, String bio) {
        this.name = name;
        this.email = email;
        this.age = age;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.bio = bio;
    }


    /** Returns the user's display name. */
    public String getName() { return name; }

    /** Returns the user's email address. */
    public String getEmail() { return email; }

    /** Returns the user's age. */
    public int getAge() { return age; }

    /** Returns the user's mailing address, or null if not set. */
    public String getAddress() { return address; }

    /** Returns the user's phone number, or null if not set. */
    public String getPhoneNumber() { return phoneNumber; }

    /** Returns the user's biography, or null if not set. */
    public String getBio() { return bio; }
}
