package com.example.appdev.bebitasept251.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.appdev.bebitasept251.entity.Student;
import com.example.appdev.bebitasept251.repository.StudentRepository;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student updateStudent(Long id, Student studentDetails) {
        Optional<Student> optionalStudent = studentRepository.findById(id);
        if (optionalStudent.isPresent()) {
            Student student = optionalStudent.get();
            student.setFirstname(studentDetails.getFirstname());
            student.setLastname(studentDetails.getLastname());
            student.setProgram(studentDetails.getProgram());
            student.setYearlevel(studentDetails.getYearlevel());
            student.setEmail(studentDetails.getEmail());
            return studentRepository.save(student);
        }
        return null;
    }

    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Student> getStudentsByProgram(String program) {
        return studentRepository.findByProgram(program);
    }

    public List<Student> getStudentsByYearLevel(Integer yearlevel) {
        return studentRepository.findByYearlevel(yearlevel);
    }

    public List<Student> searchStudentsByFirstname(String firstname) {
        return studentRepository.findByFirstnameContainingIgnoreCase(firstname);
    }

    public List<Student> searchStudentsByLastname(String lastname) {
        return studentRepository.findByLastnameContainingIgnoreCase(lastname);
    }
}
