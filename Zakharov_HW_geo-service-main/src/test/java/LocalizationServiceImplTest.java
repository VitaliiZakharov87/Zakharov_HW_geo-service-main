import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.i18n.LocalizationService;
import ru.netology.i18n.LocalizationServiceImpl;

public class LocalizationServiceImplTest {

    @Test
    void test_russian_locale() {

        LocalizationService localizationService = new LocalizationServiceImpl();

        Assertions.assertEquals(localizationService.locale(Country.RUSSIA), "Добро пожаловать");
    }

    @Test
    void test_not_russian_locale() {

        LocalizationService localizationService = new LocalizationServiceImpl();

        Assertions.assertEquals(localizationService.locale(Country.GERMANY), "Welcome");
    }
}
