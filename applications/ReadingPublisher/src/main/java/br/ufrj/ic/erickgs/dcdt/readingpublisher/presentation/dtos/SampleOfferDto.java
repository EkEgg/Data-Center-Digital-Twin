package br.ufrj.ic.erickgs.dcdt.readingpublisher.presentation.dtos;

public record SampleOfferDto (
        String measurement,
        String sensor,
        double sample
) { }