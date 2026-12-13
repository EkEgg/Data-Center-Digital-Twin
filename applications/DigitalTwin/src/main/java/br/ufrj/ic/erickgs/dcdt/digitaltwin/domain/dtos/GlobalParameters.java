package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos;

import java.time.Duration;

public record GlobalParameters(
        double temperatureSafetyMargin,
        Duration criticalTargetTime,
        Duration nonCriticalTimeTargetTime
) { }