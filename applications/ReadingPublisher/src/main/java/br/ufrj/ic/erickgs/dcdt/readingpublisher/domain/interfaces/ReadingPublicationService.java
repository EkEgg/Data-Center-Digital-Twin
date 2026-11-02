package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.interfaces;

import java.util.Collection;

public interface ReadingPublicationService {
    void publishFromSources(Collection<ReadingSource> sources);
}
