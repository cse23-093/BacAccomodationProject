package com.bac.accommodation.model;

public class Student {
    private int id;
    private String studentId;
    private String firstName;
    private String lastName;
    private String gender;
    private String nextOfKin;
    private String contact;
    private String physicalAddress;
    private String postalAddress;
    private String programme;

    public Student() {}

    public Student(String studentId, String firstName, String lastName, String gender,
                   String nextOfKin, String contact, String physicalAddress,
                   String postalAddress, String programme) {
        this.studentId = studentId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
        this.nextOfKin = nextOfKin;
        this.contact = contact;
        this.physicalAddress = physicalAddress;
        this.postalAddress = postalAddress;
        this.programme = programme;
    }

    // Getters and setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getNextOfKin() { return nextOfKin; }
    public void setNextOfKin(String nextOfKin) { this.nextOfKin = nextOfKin; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public String getPhysicalAddress() { return physicalAddress; }
    public void setPhysicalAddress(String physicalAddress) { this.physicalAddress = physicalAddress; }

    public String getPostalAddress() { return postalAddress; }
    public void setPostalAddress(String postalAddress) { this.postalAddress = postalAddress; }

    public String getProgramme() { return programme; }
    public void setProgramme(String programme) { this.programme = programme; }
}
