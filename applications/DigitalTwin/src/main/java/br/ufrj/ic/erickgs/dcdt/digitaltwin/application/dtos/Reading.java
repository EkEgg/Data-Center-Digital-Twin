package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.dtos;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.Sensor;

import java.time.Instant;

public record Reading(
        Sensor sensor,
        double value,
        Instant time
) { }
