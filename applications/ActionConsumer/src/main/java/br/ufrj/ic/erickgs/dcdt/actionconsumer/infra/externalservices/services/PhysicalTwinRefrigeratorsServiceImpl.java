package br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.externalservices.services;

import br.ufrj.ic.erickgs.dcdt.actionconsumer.application.interfaces.RefrigeratorsService;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.domain.dtos.Actuator;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.externalservices.physicaltwin.PhysicalTwinClient;
import br.ufrj.ic.erickgs.dcdt.actionconsumer.infra.externalservices.physicaltwin.dtos.RefrigeratorPatchRequestDto;
import org.springframework.stereotype.Service;

@Service
public class PhysicalTwinRefrigeratorsServiceImpl implements RefrigeratorsService {

    private final PhysicalTwinClient physicalTwinClient;

    public PhysicalTwinRefrigeratorsServiceImpl(PhysicalTwinClient physicalTwinClient) {
        this.physicalTwinClient = physicalTwinClient;
    }

    @Override
    public void setPower(Actuator refrigerator, double power) {
        physicalTwinClient.patchRefrigerator(refrigerator.name(), new RefrigeratorPatchRequestDto(
                power
        ));
    }
}
