package br.ufrj.ic.erickgs.dcdt.physicaltwin.domain.interfaces;

public interface RefrigeratorsRepository {
    void setPower(String refrigeratorId, double temperature);
}
