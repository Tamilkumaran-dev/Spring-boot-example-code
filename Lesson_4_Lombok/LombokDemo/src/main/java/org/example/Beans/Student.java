package org.example.Beans;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import org.example.Beans.WriterContainer.Writer;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Student {

    private int rollNo;
    private String name;
    private Writer Write;

}
