package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.RacksRepository;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.daos.InMemoryFileInitializedSiteDao;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities.InMemoryRack;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class InMemoryRacksRepository implements RacksRepository {

    private final Map<String, InMemoryRack> racksById;

    public InMemoryRacksRepository(InMemoryFileInitializedSiteDao siteDao) {
        this.racksById = siteDao.get().getRacks().stream()
                .collect(Collectors.toMap(InMemoryRack::getId, r -> r));
    }

    @Override
    public void setPower(String rackId, double power) {
        racksById.get(rackId).setPower(power);
    }
}
