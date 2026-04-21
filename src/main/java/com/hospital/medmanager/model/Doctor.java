package com.hospital.medmanager.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Doctor {
    private String id;
    private String name;
    private String specialty;
    private int experienceYears;
    private String phone;
    private String address;
    private String startDate;
    private String avatar;
}