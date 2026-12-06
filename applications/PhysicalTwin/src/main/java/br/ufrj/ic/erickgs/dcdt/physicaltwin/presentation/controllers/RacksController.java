package br.ufrj.ic.erickgs.dcdt.physicaltwin.presentation.controllers;

import br.ufrj.ic.erickgs.dcdt.physicaltwin.application.interfaces.RacksService;
import br.ufrj.ic.erickgs.dcdt.physicaltwin.presentation.dtos.RackPatchRequestDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("racks")
public class RacksController {

    private final RacksService racksService;

    public RacksController(RacksService racksService) {
        this.racksService = racksService;
    }

    @PatchMapping("/{rackId}")
    public ResponseEntity<?> patch(@PathVariable String rackId, @RequestBody RackPatchRequestDto requestDto) {
        racksService.setPower(rackId, requestDto.power());
        return ResponseEntity.noContent()
                .header("Content-Length", "0")
                .build();
    }

}
