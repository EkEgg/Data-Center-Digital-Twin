package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.initialization.configurations;

import org.apache.commons.math3.ode.nonstiff.EulerIntegrator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class IntegratorConfiguration {

    @Value("${integrator.step}")
    private double step;

    @Bean
    public EulerIntegrator makeEulerIntegrator() {
        return new EulerIntegrator(step);
    }
}
