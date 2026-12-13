package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.initialization.configurations;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.application.services.MatrixExponentiatorImpl;
import org.apache.commons.math3.ode.nonstiff.EulerIntegrator;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MatrixExponentiatorConfiguration {

    @Value("${matrix-exponentiator.terms}")
    private double terms;

    @Bean
    public MatrixExponentiatorImpl makeMatrixExponentiator() {
        return new MatrixExponentiatorImpl(terms);
    }
}