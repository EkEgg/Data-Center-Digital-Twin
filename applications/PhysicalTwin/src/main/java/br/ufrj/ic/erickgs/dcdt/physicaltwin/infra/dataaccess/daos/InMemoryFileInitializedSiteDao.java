package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.daos;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.dataaccess.entities.InMemorySite;
import tools.jackson.databind.ObjectMapper;

import java.io.File;
import java.time.Instant;

public class InMemoryFileInitializedSiteDao {

    private final InMemorySite site;

    public InMemoryFileInitializedSiteDao(File file) {
        ObjectMapper mapper = new ObjectMapper();
        site = mapper.readValue(file, InMemorySite.class);
        site.setTime(Instant.now());
    }

    public InMemorySite get() {
        return site;
    }
}
