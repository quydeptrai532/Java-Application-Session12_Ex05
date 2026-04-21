package com.hospital.medmanager.repository;

import com.hospital.medmanager.model.Doctor;
import java.util.List;
import java.util.Optional;

public interface DoctorRepository {
    List<Doctor> findAll();

    Optional<Doctor> findById(String id);

    List<Doctor> findByPhone(String phone);

    void save(Doctor doctor);

    void update(Doctor doctor);

    void delete(String id);
}