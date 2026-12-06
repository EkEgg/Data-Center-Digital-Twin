package br.ufrj.ic.erickgs.dcdt.physicaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.constants.LockConstants;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.RefrigeratorsService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.RefrigeratorsRepository;
import org.springframework.integration.support.locks.LockRegistry;
import org.springframework.stereotype.Service;

@Service
public class LockedRefrigeratorsServiceImpl implements RefrigeratorsService {

    private final RefrigeratorsRepository refrigeratorsRepository;
    private final LockRegistry<?> lockRegistry;

    public LockedRefrigeratorsServiceImpl(
            RefrigeratorsRepository refrigeratorsRepository,
            LockRegistry<?> lockRegistry
    ) {
        this.refrigeratorsRepository = refrigeratorsRepository;
        this.lockRegistry = lockRegistry;
    }

    private void setPowerUnlocked(String refrigeratorId, double power) {
        refrigeratorsRepository.setPower(refrigeratorId, power);
    }

    public void setPower(String refrigeratorId, double power) {
        try {
            lockRegistry.executeLocked(LockConstants.SITE_LOCK_NAME, () -> setPowerUnlocked(refrigeratorId, power));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
