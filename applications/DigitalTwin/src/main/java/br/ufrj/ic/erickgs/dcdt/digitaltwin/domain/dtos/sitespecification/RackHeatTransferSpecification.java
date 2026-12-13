package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

public record RackHeatTransferSpecification(
        String rackId,
        String zoneId,
        double factor
) { }