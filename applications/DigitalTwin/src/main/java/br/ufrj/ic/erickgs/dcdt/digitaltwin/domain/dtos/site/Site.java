package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification.SiteSpecification;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;

import java.util.Collection;
import java.util.stream.Collectors;

public record Site (
        SiteSpecification specification,
        Collection<Aisle> aisles
) {

    public Collection<MaintenanceAction> getMaintenanceActions() {
        return aisles.stream()
                .map(Aisle::getMaintenanceActions)
                .flatMap(Collection::stream)
                .collect(Collectors.toList());
    }

}
