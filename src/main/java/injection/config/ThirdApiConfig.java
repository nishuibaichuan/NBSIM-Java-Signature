package injection.config;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import thirdapi.client.ThirdApiClient;

@Component
public class ThirdApiConfig {

    // API Account Information
    private static final String THIRD_APIID = "2dd34dc3xxxx112";
    private static final String THIRD_SALTKEY = "adc0axxxx35141";

    @Bean
    public ThirdApiClient thirdApiClient() {
        ThirdApiClient thirdApiClient = new ThirdApiClient(THIRD_APIID,THIRD_SALTKEY);
        return thirdApiClient;
    }

}
