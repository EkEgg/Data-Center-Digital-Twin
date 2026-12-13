package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

public record ZoneHeatTransferSpecification(
        String sourceZoneId,
        String destinationZoneId,
        double factor
) { }