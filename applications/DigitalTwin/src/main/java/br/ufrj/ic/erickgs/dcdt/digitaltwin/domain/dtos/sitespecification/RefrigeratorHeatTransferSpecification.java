package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

public record RefrigeratorHeatTransferSpecification(
        String refrigeratorId,
        String zoneId,
        double factor
) { }