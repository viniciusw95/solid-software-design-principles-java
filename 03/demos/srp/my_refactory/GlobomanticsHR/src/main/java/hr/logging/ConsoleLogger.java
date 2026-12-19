package hr.logging;

import java.io.IOException;

public class ConsoleLogger {

    public void info(String s) {
        System.out.println(s);
    }

    public void error(String s, IOException e) {
        System.out.println(s + ": " + e);
    }
}
