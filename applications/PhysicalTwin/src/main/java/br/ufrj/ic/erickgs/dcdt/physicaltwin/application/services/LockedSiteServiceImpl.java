package br.ufrj.ic.erickgs.dcdt.physicaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.constants.LockConstants;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.SiteService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.SiteRepository;
import org.springframework.integration.support.locks.LockRegistry;
import org.springframework.stereotype.Service;

@Service
public class LockedSiteServiceImpl implements SiteService {

    private final SiteRepository siteRepository;
    private final LockRegistry<?> lockRegistry;

    public LockedSiteServiceImpl(SiteRepository siteRepository, LockRegistry<?> lockRegistry) {
        this.siteRepository = siteRepository;
        this.lockRegistry = lockRegistry;
    }

    private void setOutsideTemperatureUnlocked(double temperature) {
        siteRepository.setOutsideTemperature(temperature);
    }

    public void setOutsideTemperature(double temperature) {
        try {
            lockRegistry.executeLocked(LockConstants.SITE_LOCK_NAME, () -> setOutsideTemperatureUnlocked(temperature));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
