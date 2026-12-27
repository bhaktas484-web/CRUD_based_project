package com.example.demo.controller;

import com.example.demo.service.StudentService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import com.example.demo.entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;



@RestController
@RequestMapping("/api/students")
public class StudentController {
    private StudentService studentService;

    StudentController(StudentService studentService){

        this.studentService=studentService;
    }

    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        Student createdStudent = studentService.createStudent(student);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }
    @GetMapping("/get")
    public ResponseEntity<Student>getStudent(@RequestParam Long id){
       Student StudentRes = studentService.getStudent(id);
       if(StudentRes==null){
           return ResponseEntity.notFound().build();
       }
       return ResponseEntity.ok(StudentRes);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<Student>>getAllStudent(){
        List<Student> StudentRes = studentService.getAllStudent();
        if(StudentRes.isEmpty()){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(StudentRes);
    }

    @PutMapping("/update")
    public ResponseEntity<Student>updateStudent(@RequestBody Student studentdet, @RequestParam Long id){
        Student StudentUpdate = studentService.updateStudent(id,studentdet);
        if(StudentUpdate==null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(StudentUpdate);
    }
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteStudent(@RequestParam Long id) {
        Boolean isDeleted = studentService.deleteStudent(id);

        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record deleted");
    }
    @PatchMapping("/delete-soft")
    public ResponseEntity<String> deleteStudentSoftly(@RequestParam Long id) {
        Boolean isDeleted = studentService.deleteStudentSoftly(id);

        if(!isDeleted) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok("Record deleted");
    }
}
