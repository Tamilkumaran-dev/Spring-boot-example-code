package org.example.Beans;

import lombok.Data;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component("Std3")
@Scope("prototype")
@Data
public class Student {

    private int rollNo;
    private String name;

}
