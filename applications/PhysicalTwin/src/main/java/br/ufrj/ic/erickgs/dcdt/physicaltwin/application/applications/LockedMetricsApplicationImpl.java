package br.ufrj.ic.erickgs.dcdt.physicaltwin.application.applications;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.constants.LockConstants;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.MetricsService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.SiteTimeEvolutionService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos.Site;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.MetricsApplication;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.SiteRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.integration.support.locks.LockRegistry;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

@Service
public class LockedMetricsApplicationImpl implements MetricsApplication {

    private final SiteRepository siteRepository;
    private final SiteTimeEvolutionService siteTimeEvolutionService;
    private final MetricsService metricsService;

    private final LockRegistry<?> lockRegistry;

    private final Logger logger = LoggerFactory.getLogger(LockedMetricsApplicationImpl.class);

    public LockedMetricsApplicationImpl(
            SiteRepository siteRepository,
            SiteTimeEvolutionService siteTimeEvolutionService,
            MetricsService metricsService,
            LockRegistry<?> lockRegistry
    ) {
        this.siteRepository = siteRepository;
        this.siteTimeEvolutionService = siteTimeEvolutionService;
        this.metricsService = metricsService;
        this.lockRegistry = lockRegistry;
    }

    private void emitCurrentUnlocked() {

        logger.info("Generating new metrics.");

        Site siteBefore = siteRepository.getLatest();

        Duration timeDelta = siteBefore.time().until(Instant.now());
        Site siteNow = siteTimeEvolutionService.evolve(siteBefore, timeDelta);

        siteRepository.update(siteNow);
        metricsService.emit(siteNow);

        logger.info("Metrics emitted.");
    }

    @Override
    public void emitCurrent() {
        try {
            lockRegistry.executeLocked(LockConstants.SITE_LOCK_NAME, this::emitCurrentUnlocked);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
