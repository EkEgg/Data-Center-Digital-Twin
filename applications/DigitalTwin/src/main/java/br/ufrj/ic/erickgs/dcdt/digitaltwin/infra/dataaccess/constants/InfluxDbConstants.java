package br.ufrj.ic.erickgs.dcdt.digitaltwin.infra.dataaccess.constants;

import java.util.Collection;
import java.util.Set;

public class InfluxDbConstants {

    public static final String TEMPERATURE_MEASUREMENT = "temperature";
    public static final String HUMIDITY_MEASUREMENT = "humidity";

    public static final Collection<String> MEASUREMENTS = Set.of(
            TEMPERATURE_MEASUREMENT,
            HUMIDITY_MEASUREMENT
    );
}
