package br.ufrj.ic.erickgs.dcdt.readingpublisher.domain.dto;

public record SensorStateParameters (
        double minValueForAcceptance,
        double maxValueForAcceptance,
        double maxDeltaForAcceptance,
        int minSamplesForValidation,
        boolean keepReadingsNew
) { }
