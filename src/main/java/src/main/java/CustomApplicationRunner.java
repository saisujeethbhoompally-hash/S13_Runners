package src.main.java;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class CustomApplicationRunner implements ApplicationRunner{
public void run(ApplicationArguments args) {
	System.out.println(" Appliction Runner loaded at the time of application start ");
}
}
