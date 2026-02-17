package phonejavaclass;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import phonexml.PhoneEntity;

import java.util.List;

@Configuration
public class MyConfigFile {

 @Bean
    public PhoneManagerImpl pmi()
 {
     return new PhoneManagerImpl();
    }

    @Bean
    public PhoneManagerService pms(PhoneManagerDao phoneManagerService)
    {
        return new PhoneManagerService(phoneManagerService);
    }

}
