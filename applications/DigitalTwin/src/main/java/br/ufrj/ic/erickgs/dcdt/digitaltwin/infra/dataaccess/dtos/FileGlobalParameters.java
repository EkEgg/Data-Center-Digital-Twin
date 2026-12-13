package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.dtos;

public record FileGlobalParameters(
        double temperatureSafetyMargin,
        double criticalTargetTime,
        double nonCriticalTimeTargetTime
) { }
