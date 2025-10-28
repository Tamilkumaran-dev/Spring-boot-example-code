package org.example.Beans.WriterContainer;

import org.springframework.stereotype.Component;

@Component("Pencil")
public class Pencil implements Writer{
    @Override
    public void writeBy() {
        System.out.println("Writing using pencil");
    }
}
