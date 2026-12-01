import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.core.importer.ClassFileImporter;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.Test;

import static com.tngtech.archunit.lang.syntax.ArchRuleDefinition.noClasses;

public class ArchitectureTest {

    // ЯВНО указываем пакеты, которые нужно проверить
    private final JavaClasses classes = new ClassFileImporter()
            .importPackages("model", "workout", "service", "repository", "presentation", "config");

    @Test
    void domainShouldNotDependOnOtherLayers() {
        ArchRule rule = noClasses()
                .that().resideInAnyPackage("..main.java.model..", "..main.java.workout..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..main.java.service..", "..main.java.repository..", "..main.java.presentation..", "..main.java.config..")
                .allowEmptyShould(true); // Разрешаем, если вдруг пакет пустой

        rule.check(classes);
    }

    @Test
    void repositoryShouldNotDependOnServiceOrPresentation() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("..main.java.repository..")
                .should().dependOnClassesThat()
                .resideInAnyPackage("..main.java.service..", "..main.java.presentation..")
                .allowEmptyShould(true);

        rule.check(classes);
    }

    @Test
    void serviceShouldNotDependOnPresentation() {
        ArchRule rule = noClasses()
                .that().resideInAPackage("..main.java.service..")
                .should().dependOnClassesThat()
                .resideInAPackage("..main.java.presentation..")
                .allowEmptyShould(true);

        rule.check(classes);
    }
}