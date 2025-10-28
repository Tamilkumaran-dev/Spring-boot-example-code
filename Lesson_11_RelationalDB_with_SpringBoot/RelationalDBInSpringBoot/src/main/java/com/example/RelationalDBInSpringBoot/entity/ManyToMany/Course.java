package com.example.RelationalDBInSpringBoot.entity.ManyToMany;


import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data
@Entity
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String course;

    @ManyToMany(mappedBy = "course", cascade = CascadeType.ALL)
    private List<Student> students_enrolled;

}
