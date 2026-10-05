package br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.dataaccess.mappings;

import br.ufrj.ic.erickgs.dcdt.readingconsumer.domain.dtos.Reading;
import br.ufrj.ic.erickgs.dcdt.readingconsumer.infra.dataaccess.constants.InfluxDbConstants;
import com.influxdb.v3.client.Point;

public final class InfluxDbMappings {

    public static Point toPoint(Reading reading) {
        return Point.measurement(reading.measurement().id())
                .setTag(InfluxDbConstants.READING_ORIGIN_TAG, reading.origin().id())
                .setField(InfluxDbConstants.READING_VALUE_FIELD, reading.value())
                .setTimestamp(reading.time());
    }
}
