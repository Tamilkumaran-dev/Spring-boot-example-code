package org.example.Beans.WriterContainer;

import org.springframework.stereotype.Component;

@Component("Pen")
public class Pen implements Writer{

    @Override
    public void writeBy() {
        System.out.println("Writing using pen");
    }
}
