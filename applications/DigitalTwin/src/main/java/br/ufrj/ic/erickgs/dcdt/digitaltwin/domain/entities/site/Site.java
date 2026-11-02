package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.site;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.constants.SiteConstants;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.actions.RackCoolingAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.actions.RackHeatingAction;
import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.interfaces.MaintenanceAction;

import java.util.ArrayList;
import java.util.Collection;

public class Site {

    private final Aisle aisle;

    public Site(Aisle aisle) {
        this.aisle = aisle;
    }

    public Aisle aisle() {
        return aisle;
    }

    public Collection<MaintenanceAction> getNecessaryActions() {

        Collection<MaintenanceAction> actions = new ArrayList<>();

        Rack[] racks = aisle.racks();
        for (int i = 0; i < racks.length; i++) {

            Rack rack = racks[i];

            if (rack.temperature() > SiteConstants.MAX_RACK_TEMPERATURE) {
                actions.add(new RackCoolingAction(i));
            } else if (rack.temperature() < SiteConstants.MIN_RACK_TEMPERATURE) {
                actions.add(new RackHeatingAction(i));
            }
        }

        return actions;
    }
}
