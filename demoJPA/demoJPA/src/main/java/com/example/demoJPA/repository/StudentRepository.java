
package com.example.demoJPA.repository;

import com.example.demoJPA.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
//
//@Repository
//public interface StudentRepository extends JpaRepository <Student,Integer>{
//    List<Student> findByTechnology(String technology );
//    @Query(nativeQuery = true,
//    value="select * from student where gender=;gender AND technology=:technology")
//    List<Student> findByGenderAndTechnology(@Param("gender")String gender,
//                                            @Param("technology")String technology);
//}
@Repository
public interface StudentRepository extends JpaRepository <Student,Integer>{

    List<Student> findByTechnology(String technology);

    @Query(
            value = "SELECT * FROM student WHERE gender = :gender AND technology = :technology",
            nativeQuery = true
    )
    List<Student> findByGenderAndTechnology(
            @Param("gender") String gender,
            @Param("technology") String technology
    );
}