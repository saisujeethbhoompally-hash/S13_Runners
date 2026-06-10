package src.main.java;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
@Component
public class CustomCommandLineRunners implements CommandLineRunner {
public void run(String ... args) {
	System.out.println("Custom Command Line Runners loaded at the time of Application Starting");
}
}
