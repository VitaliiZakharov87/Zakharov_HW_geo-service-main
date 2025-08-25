import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoService;
import ru.netology.i18n.LocalizationService;
import ru.netology.sender.MessageSender;
import ru.netology.sender.MessageSenderImpl;

import java.util.HashMap;
import java.util.Map;

public class MessageSenderImplTest {

    public static final String Russian_IP = "172.0.00.00";
    public static final String Russian_Message = "Рады вас видеть";

    @Test
    void test_get_russian_message_send() {
        GeoService geoService = Mockito.mock(GeoService.class);
        LocalizationService localizationService = Mockito.mock(LocalizationService.class);

        Mockito.when(geoService.byIp(Russian_IP))
                .thenReturn(new Location("Lobnya", Country.RUSSIA, "Lenina", 19));
        Mockito.when(localizationService.locale(Country.RUSSIA))
                .thenReturn(Russian_Message);

        MessageSender messageSender = new MessageSenderImpl(geoService, localizationService);

        Map<String, String> headers = new HashMap<String, String>();
        headers.put(MessageSenderImpl.IP_ADDRESS_HEADER, Russian_IP);
        messageSender.send(headers);

        Assertions.assertEquals(messageSender.send(headers), Russian_Message);
    }

    public static final String USA_IP = "96.0.00.00";
    public static final String USA_Message = "Nice to see you";

    @Test
    void test_get_american_message_send() {
        GeoService geoService = Mockito.mock(GeoService.class);
        LocalizationService localizationService = Mockito.mock(LocalizationService.class);

        Mockito.when(geoService.byIp(USA_IP))
                .thenReturn(new Location("Houston", Country.USA, "Kirby Drive", 1));
        Mockito.when(localizationService.locale(Country.USA))
                .thenReturn(USA_Message);

        MessageSender messageSender = new MessageSenderImpl(geoService, localizationService);

        Map<String, String> headers = new HashMap<String, String>();
        headers.put(MessageSenderImpl.IP_ADDRESS_HEADER, USA_IP);
        messageSender.send(headers);

        Assertions.assertEquals(messageSender.send(headers), USA_Message);
    }
}
