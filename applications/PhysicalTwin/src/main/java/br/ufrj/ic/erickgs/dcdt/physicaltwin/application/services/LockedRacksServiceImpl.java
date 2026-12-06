package br.ufrj.ic.erickgs.dcdt.physicaltwin.application.services;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.constants.LockConstants;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.RacksService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.RacksRepository;
import org.springframework.integration.support.locks.LockRegistry;
import org.springframework.stereotype.Service;

@Service
public class LockedRacksServiceImpl implements RacksService {

    private final RacksRepository racksRepository;
    private final LockRegistry<?> lockRegistry;

    public LockedRacksServiceImpl(RacksRepository racksRepository, LockRegistry<?> lockRegistry) {
        this.racksRepository = racksRepository;
        this.lockRegistry = lockRegistry;
    }

    private void setPowerUnlocked(String rackId, double power) {
        racksRepository.setPower(rackId, power);
    }

    public void setPower(String rackId, double power) {
        try {
            lockRegistry.executeLocked(LockConstants.SITE_LOCK_NAME, () -> setPowerUnlocked(rackId, power));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
