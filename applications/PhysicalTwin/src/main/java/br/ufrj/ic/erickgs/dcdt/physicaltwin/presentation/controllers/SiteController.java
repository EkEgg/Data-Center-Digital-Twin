package br.ufrj.ic.erickgs.dcdt.physicaltwin.presentation.controllers;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.SiteService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.presentation.dtos.SitePatchRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("site")
public class SiteController {

    private final SiteService siteService;

    public SiteController(SiteService siteService) {
        this.siteService = siteService;
    }

    @PatchMapping()
    public ResponseEntity<?> patch(@RequestBody SitePatchRequestDto request) {
        siteService.setOutsideTemperature(request.outsideTemperature());
        return ResponseEntity.noContent()
                .header("Content-Length", "0")
                .build();
    }

}
