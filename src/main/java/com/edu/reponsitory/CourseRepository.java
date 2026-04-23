package com.edu.reponsitory;

import com.edu.model.Course;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
@Repository
public class CourseRepository {
    private List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        Course c1 = new Course();
        c1.setCode("IELTS-6.5");
        c1.setName("IELTS Target 6.5");
        c1.setDescription("Lộ trình IELTS từ 5.0 lên 6.5");
        c1.setTeacher("Mr. John");
        c1.setDuration(120);
        c1.setFee(5000000);
        c1.setFull(false);
        c1.setStudentCount(0);
        c1.setStartDate("2026-05-01");
        courses.add(c1);

        Course c2 = new Course();
        c2.setCode("IELTS-7.5");
        c2.setName("IELTS Intensive 7.5");
        c2.setDescription("Khóa học cấp tốc đạt mục tiêu 7.5+");
        c2.setTeacher("Ms. Sarah");
        c2.setDuration(150);
        c2.setFee(8500000);
        c2.setFull(false);
        c2.setStudentCount(5);
        c2.setStartDate("2026-06-15");
        courses.add(c2);

        Course c3 = new Course();
        c3.setCode("TOEIC-650");
        c3.setName("TOEIC Breakthrough 650");
        c3.setDescription("Luyện đề và mẹo thi TOEIC format mới");
        c3.setTeacher("Mr. Alex");
        c3.setDuration(80);
        c3.setFee(3200000);
        c3.setFull(true);
        c3.setStudentCount(30);
        c3.setStartDate("2026-05-20");
        courses.add(c3);

        Course c4 = new Course();
        c3.setCode("TOEIC-750");
        c3.setName("TOEIC Breakthrough 750");
        c3.setDescription("Luyện đề format mới");
        c3.setTeacher("Mr. Steve");
        c3.setDuration(50);
        c3.setFee(4200000);
        c3.setFull(true);
        c3.setStudentCount(10);
        c3.setStartDate("2026-05-10");
        courses.add(c4);

        Course c5 = new Course();
        c3.setCode("TOEIC-550");
        c3.setName("TOEIC Breakthrough 650");
        c3.setDescription("Luyện đề và học các loại đề");
        c3.setTeacher("Mr. Sayori");
        c3.setDuration(100);
        c3.setFee(4000000);
        c3.setFull(true);
        c3.setStudentCount(40);
        c3.setStartDate("2026-07-24");
        courses.add(c5);
    }

    public List<Course> findAll() { return courses; }
    public Course findByCode(String code) {
        return courses.stream().filter(c -> c.getCode().equals(code)).findFirst().orElse(null);
    }
    public void delete(String code) {
        courses.removeIf(c -> c.getCode().equals(code));
    }

    public void update(Course updatedCourse) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getCode().equals(updatedCourse.getCode())) {
                courses.set(i, updatedCourse);
                return;
            }
        }
    }
}
