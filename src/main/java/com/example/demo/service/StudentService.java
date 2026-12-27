package com.example.demo.service;

import org.springframework.stereotype.Service;
import com.example.demo.repository.StudentRepository;
import com.example.demo.entity.Student;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    private StudentRepository studentRepository;
     StudentService(StudentRepository studentRepository){

         this.studentRepository=studentRepository;
     }

     public Student createStudent(Student studentDetails){
         studentDetails.setDeleted(false);
         Student studentResp = studentRepository.save(studentDetails);
         return studentResp;
     }
    public Student getStudent(Long id){
         Optional<Student> StudentRes = studentRepository.findByIdAndDeletedIsFalse(id);
         if(StudentRes.isPresent()){
             return StudentRes.get();
         }
         return null;
    }

    public List<Student> getAllStudent(){
        List<Student> StudentRes = studentRepository.findByDeletedIsFalse();

        return StudentRes;
    }

    public Student updateStudent(Long id,Student studentDet){
        Optional<Student> StudentRes = studentRepository.findByIdAndDeletedIsFalse(id);
        if(StudentRes.isEmpty()){
            return null;
        }
        Student studentToSave = StudentRes.get();
        studentToSave.setName(studentDet.getName());
        studentToSave.setRoll(studentDet.getRoll());
        studentToSave.setSubject(studentDet.getSubject());
        studentToSave.setEmail(studentDet.getEmail());
        studentToSave.setAge(studentDet.getAge());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);

    }
    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) return false;

        studentRepository.deleteById(id);

        return true;
    }
    public Boolean deleteStudentSoftly(Long id) {
        Optional<Student> existingStudent =
                studentRepository.findByIdAndDeletedIsFalse(id);

        if(existingStudent.isEmpty()) {
            return false;
        }

        Student studentToSave = existingStudent.get();
        studentToSave.setDeleted(true);
        studentRepository.save(studentToSave);

        return true;
    }
}
