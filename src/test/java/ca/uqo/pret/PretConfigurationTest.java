
package ca.uqo.pret;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.Clock;

import org.junit.jupiter.api.Test;

class PretConfigurationTest {

    @Test
    void doitCreerUneHorloge() {
        PretConfiguration configuration =
            new PretConfiguration();

        Clock clock = configuration.clock();

        assertNotNull(clock);
    }

    @Test
    void doitCreerLeServicePret() {
        PretConfiguration configuration =
            new PretConfiguration();

        PretRepository prets = mock(PretRepository.class);
        MaterielRepository materiels =
            mock(MaterielRepository.class);
        Clock clock = Clock.systemDefaultZone();

        ServicePret service =
            configuration.servicePret(prets, materiels, clock);

        assertNotNull(service);
    }
}
