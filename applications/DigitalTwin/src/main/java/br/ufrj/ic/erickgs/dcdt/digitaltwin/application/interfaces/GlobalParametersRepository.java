package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.GlobalParameters;

public interface GlobalParametersRepository {
    GlobalParameters getLatestGlobalParameters();
}
