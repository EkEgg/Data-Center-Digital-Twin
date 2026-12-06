package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.initialization.configurations;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.support.locks.DefaultLockRegistry;
import org.springframework.integration.support.locks.LockRegistry;

@Configuration
public class LockConfigurations {
    @Bean
    public LockRegistry<?> makeDefaultLockRegistry() {
        return new DefaultLockRegistry();
    }
}
