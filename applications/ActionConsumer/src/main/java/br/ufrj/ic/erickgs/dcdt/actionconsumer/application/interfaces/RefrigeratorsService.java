package br.ufrj.ic.erickgs.dcdt.actionconsumer.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.Actuator;

public interface RefrigeratorsService {
    void setPower(Actuator refrigerator, double power);
}
