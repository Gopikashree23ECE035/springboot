package com.example.demoJPA.controller;
import com.example.demoJPA.model.Student;
import com.example.demoJPA.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class StudentController {
    @Autowired
    StudentService s;

    @GetMapping("/Students")
    public List<Student> getAllStudent(){
        return s.StudentService();
    }

    @PostMapping ("/Students")
    public String addStudent(@RequestBody Student stu){
        s.addStudent(stu);
        return "added";
    }
    @GetMapping("/Students/{rno}")
    public Student getStudentByRno(@PathVariable("rno")int rno){
        return s.getStudentByRno(rno);
    }
    @PutMapping("/Students")

    public String updateStudent(@RequestBody Student stu){
        s.updateStudent(stu);
        return "updated";
    }
    @DeleteMapping("/Students/{rno}")
    public String deleteStudent(@PathVariable("rno")int rno){
        s.deleteStudent(rno);
        return "deleted";
    }
    @DeleteMapping("/Students/clear")
    public String deleteAllStudent(){
        s.deleteAllStudent();
        return "All Students are Deleted";
    }
    @GetMapping("/Students/technology/{tech}")
    public List<Student>getStudentByTechnology(@PathVariable("tech")String str){
        return s.getStudentByTechnology(str);
    }
//    @PostMapping("/Students/filter")
//    public List<Student>getStudentBygenderAndTechnology(@Param("gender")String gender,
//                                                         @Param("technology") String tech){
//        return s.getStudentByGenderAndTechnology(gender,tech);
//    }
//@PostMapping("/Students/filter")
//public List<Student>getStudentBygenederAndTechnology(@Param("gender")String gender,
//                                                     @Param("technology") String tech){
//    return s.getStudentByGenderAndTechnology(gender,tech);
//}
@PostMapping("/Students/filter")
public List<Student> getStudentByGenderAndTechnology(
        @RequestParam String gender,
        @RequestParam String technology) {

    return s.getStudentByGenderAndTechnology(gender, technology);
}

}
