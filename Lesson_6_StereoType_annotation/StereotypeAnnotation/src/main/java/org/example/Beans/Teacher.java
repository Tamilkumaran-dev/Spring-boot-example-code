package org.example.Beans;

import lombok.Data;
import org.example.Beans.WriterContainer.Writer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Data
public class Teacher {

    private Writer write;

    @Autowired
    Teacher(@Qualifier("Pen") Writer write){
        this.write = write;
    }

    Teacher(){}
}
