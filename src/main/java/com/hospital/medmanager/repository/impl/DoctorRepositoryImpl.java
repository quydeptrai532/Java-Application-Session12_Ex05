package com.hospital.medmanager.repository.impl;

import com.hospital.medmanager.model.Doctor;
import com.hospital.medmanager.repository.DoctorRepository;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class DoctorRepositoryImpl implements DoctorRepository {

    private final List<Doctor> doctors = new ArrayList<>();

    public DoctorRepositoryImpl() {
        doctors.add(new Doctor("BS01", "Nguyễn Văn A", "Tim mạch", 10, "0901234567", "Hà Nội", "2020-01-15", "avatar1.png"));
        doctors.add(new Doctor("BS02", "Trần Thị B", "Nhi khoa", 5, "0987654321", "Đà Nẵng", "2021-03-10", "avatar2.png"));
        doctors.add(new Doctor("BS03", "Lê Văn C", "Chấn thương chỉnh hình", 8, "0911223344", "TP.HCM", "2019-06-20", "avatar3.png"));
    }

    @Override
    public List<Doctor> findAll() {
        return doctors;
    }

    @Override
    public Optional<Doctor> findById(String id) {
        return doctors.stream()
                .filter(doctor -> doctor.getId().equals(id))
                .findFirst();
    }

    @Override
    public List<Doctor> findByPhone(String phone) {
        // Tìm kiếm tương đối (chứa chuỗi số điện thoại)
        return doctors.stream()
                .filter(doctor -> doctor.getPhone().contains(phone))
                .collect(Collectors.toList());
    }

    @Override
    public void save(Doctor doctor) {
        doctors.add(doctor);
    }

    @Override
    public void update(Doctor doctor) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(doctor.getId())) {
                doctors.set(i, doctor); // Ghi đè thông tin bác sĩ cũ
                return;
            }
        }
    }

    @Override
    public void delete(String id) {
        doctors.removeIf(doctor -> doctor.getId().equals(id));
    }
}