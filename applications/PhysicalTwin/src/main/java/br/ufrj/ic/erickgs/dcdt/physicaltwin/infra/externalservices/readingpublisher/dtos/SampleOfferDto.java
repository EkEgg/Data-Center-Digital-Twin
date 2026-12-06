package br.ufrj.ic.erickgs.dcdt.physicaltwin.infra.externalservices.readingpublisher.dtos;

public record SampleOfferDto (
        SensorDto sensor,
        double sample
) { }