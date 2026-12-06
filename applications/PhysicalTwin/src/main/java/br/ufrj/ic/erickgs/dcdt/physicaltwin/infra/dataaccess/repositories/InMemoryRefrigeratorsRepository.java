package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.RefrigeratorsRepository;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.daos.InMemoryFileInitializedSiteDao;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities.InMemoryRefrigerator;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class InMemoryRefrigeratorsRepository implements RefrigeratorsRepository {

    private final Map<String, InMemoryRefrigerator> refrigeratorsById;

    public InMemoryRefrigeratorsRepository(InMemoryFileInitializedSiteDao siteDao) {
        this.refrigeratorsById = siteDao.get().getRefrigerators().stream()
                .collect(Collectors.toMap(InMemoryRefrigerator::getId, r -> r));
    }

    @Override
    public void setPower(String refrigeratorId, double power) {
        refrigeratorsById.get(refrigeratorId).setPower(power);
    }
}
