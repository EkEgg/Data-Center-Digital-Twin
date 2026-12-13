package br.ufrj.ic.erickgs.dcdt.digitaltwin.application.interfaces;

import br.ufrj.ic.erickgs.dcdt.digitaltwin.domain.dtos.SiteParameter;

import java.util.Collection;

public interface SiteParametersRepository {
    Collection<SiteParameter> getLatestParameters(Collection<String> parameterNames);
}
