package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.site;

public record HeatTransfer<T>(
        T source,
        Zone zone,
        double factor
) { }