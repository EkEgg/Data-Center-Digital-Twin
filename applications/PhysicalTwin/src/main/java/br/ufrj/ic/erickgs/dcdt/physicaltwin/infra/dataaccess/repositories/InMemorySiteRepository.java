package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.repositories;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos.Site;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos.Zone;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces.SiteRepository;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.daos.InMemoryFileInitializedSiteDao;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities.InMemorySite;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.mappings.InMemoryMappings;
import org.springframework.stereotype.Repository;

import java.util.Map;
import java.util.stream.Collectors;

@Repository
public class InMemorySiteRepository implements SiteRepository {

    private final InMemoryFileInitializedSiteDao siteDao;

    public InMemorySiteRepository(InMemoryFileInitializedSiteDao siteDao) {
        this.siteDao = siteDao;
    }

    @Override
    public void setOutsideTemperature(double temperature) {
        siteDao.get().setOutsideTemperature(temperature);
    }

    @Override
    public Site getLatest() {
        return InMemoryMappings.toSite(siteDao.get());
    }

    @Override
    public void update(Site site) {

        InMemorySite inMemorySite = siteDao.get();
        inMemorySite.setOutsideTemperature(site.outsideTemperature());
        inMemorySite.setTime(site.time());

        Map<String, Zone> zonesById = site.zones().stream().collect(Collectors.toMap(Zone::id, z -> z));
        inMemorySite.getZones().forEach(inMemoryZone -> {
            inMemoryZone.setTemperature(zonesById.get(inMemoryZone.getId()).temperature());
        });
    }
}
