package br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.entities.site;

public class Aisle {

    private final Rack[] racks;

    public Aisle(Rack[] racks) {
        this.racks = racks;
    }

    public Rack[] racks() {
        return racks;
    }
}
