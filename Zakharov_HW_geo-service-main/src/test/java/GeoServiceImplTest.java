import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.geo.GeoService;
import ru.netology.geo.GeoServiceImpl;
import ru.netology.i18n.LocalizationService;
import ru.netology.i18n.LocalizationServiceImpl;

public class GeoServiceImplTest {

    public static final String LOCALHOST = "127.0.0.1";
    public static final String Russian_IP = "172.0.00.00";
    public static final String USA_IP = "96.00.000.000";

    @Test
    void test_byIp_LOCALHOST() {
        GeoService geoService = new GeoServiceImpl();
        Assertions.assertNull(geoService.byIp(LOCALHOST).getCountry());
    }

    @Test
    void test_byIp_Russian_IP() {
        GeoService geoService = new GeoServiceImpl();
        Assertions.assertEquals(geoService.byIp(Russian_IP).getCountry(), Country.RUSSIA);
    }

    @Test
    void test_byIp_USA_IP() {
        GeoService geoService = new GeoServiceImpl();
        Assertions.assertEquals(geoService.byIp(USA_IP).getCountry(), Country.USA);
    }

    @Test
    void test_byIp_Another_IP() {
        GeoService geoService = new GeoServiceImpl();
        Assertions.assertNull(geoService.byIp("88.54.123.46"));
    }


}
