
package ca.uqo.pret;

import java.time.Clock;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PretConfiguration {

    @Bean
    public Clock clock() {
        return Clock.systemDefaultZone();
    }

    @Bean
    public ServicePret servicePret(
            PretRepository prets,
            MaterielRepository materiels,
            Clock clock) {

        return new ServicePret(prets, materiels, clock);
    }
}
