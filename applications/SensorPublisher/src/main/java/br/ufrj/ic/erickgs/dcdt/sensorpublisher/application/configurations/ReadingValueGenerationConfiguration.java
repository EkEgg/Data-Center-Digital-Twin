package br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.configurations;

import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.interfaces.ReadingValueGenerationStrategy;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.services.ReadingGenerationServiceImpl;
import br.ufrj.ic.erickgs.dcdt.sensorpublisher.application.strategies.SineSamplingStrategy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Map;
import java.util.function.Supplier;

@Configuration
public class ReadingValueGenerationConfiguration {

    @Value("${reading-value-generation.strategy}")
    private String strategyName;


    @Value("${reading-value-generation.time-multiplier}")
    private Double timeMultiplier;

    @Value("${reading-value-generation.time-offset}")
    private Double timeOffset;

    @Value("${reading-value-generation.sine-multiplier}")
    private Double sineMultiplier;

    @Value("${reading-value-generation.sine-offset}")
    private Double sineOffset;


    private final Map<String, Supplier<ReadingValueGenerationStrategy>> strategyNameToStrategySupplier = Map.of(
            "sine-sampling", () -> new SineSamplingStrategy(
                    timeMultiplier,
                    timeOffset,
                    sineMultiplier,
                    sineOffset
            )
    );


    @Bean
    public ReadingGenerationServiceImpl makeReadingValueGenerationService() {
        Supplier<ReadingValueGenerationStrategy> strategySupplier = strategyNameToStrategySupplier.get(strategyName);
        ReadingValueGenerationStrategy strategy = strategySupplier.get();
        return new ReadingGenerationServiceImpl(strategy);
    }
}
