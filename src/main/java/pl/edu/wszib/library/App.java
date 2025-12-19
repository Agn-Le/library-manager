package pl.edu.wszib.library;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import pl.edu.wszib.library.configuration.AppConfiguration;
import pl.edu.wszib.library.core.ICore;

public class App {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("   TERMINALOWY MENADŻER BIBLIOTEKI");
        System.out.println("========================================");
        System.out.println();
        System.out.println("=== Logowanie ===");

        // Login: admin, Hasło: admin123
        // Login: user, Hasło: user123

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfiguration.class);
        ICore core = context.getBean(ICore.class);

        core.run();
    }
}
