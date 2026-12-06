package br.ufrj.ic.erickgs.dcdt.physicaltwin.presentation.controllers;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.RefrigeratorsService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.presentation.dtos.RefrigeratorPatchRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("refrigerators")
public class RefrigeratorsController {

    private final RefrigeratorsService refrigeratorsService;

    public RefrigeratorsController(RefrigeratorsService refrigeratorsService) {
        this.refrigeratorsService = refrigeratorsService;
    }

    @PatchMapping("/{refrigeratorId}")
    public ResponseEntity<?> patch(@PathVariable String refrigeratorId, @RequestBody RefrigeratorPatchRequestDto requestDto) {
        refrigeratorsService.setPower(refrigeratorId, requestDto.power());
        return ResponseEntity.noContent()
                .header("Content-Length", "0")
                .build();
    }

}
