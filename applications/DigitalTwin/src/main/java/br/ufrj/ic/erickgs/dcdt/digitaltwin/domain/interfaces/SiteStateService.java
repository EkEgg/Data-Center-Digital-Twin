package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site.Site;

public interface SiteStateService {
    Site getCurrentState();
}
