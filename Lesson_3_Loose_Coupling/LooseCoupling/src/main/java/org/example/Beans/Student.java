package org.example.Beans;

import org.example.Beans.WriterContainer.Pen;
import org.example.Beans.WriterContainer.Writer;

public class Student {

    private Writer Write;

    public void setWrite(Writer write) {
        Write = write;
    }

    public Writer getWrite() {
        return Write;
    }
}
