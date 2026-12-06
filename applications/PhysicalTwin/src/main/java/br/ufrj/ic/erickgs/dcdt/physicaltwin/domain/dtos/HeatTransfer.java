package br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.dtos;

public record HeatTransfer<T>(
        T source,
        Zone zone,
        double factor
) { }