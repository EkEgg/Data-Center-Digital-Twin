package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

import java.util.Collection;

public record SiteSpecification (
        Collection<AisleSpecification> aisles
) { }
