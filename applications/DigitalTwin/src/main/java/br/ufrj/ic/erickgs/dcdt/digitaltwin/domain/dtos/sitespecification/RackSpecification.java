package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.sitespecification;

public record RackSpecification (
    double minTemperature,
    double maxTemperature,
    double targetMinTemperature,
    double minHumidity,
    double maxHumidity
) { }
