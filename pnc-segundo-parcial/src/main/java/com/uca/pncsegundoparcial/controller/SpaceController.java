package com.uca.pncsegundoparcial.controller;

import com.uca.pncsegundoparcial.Repository.SpaceRepository;
import com.uca.pncsegundoparcial.dto.GeneralResponse;
import com.uca.pncsegundoparcial.dto.request.SpaceDTORequest;
import com.uca.pncsegundoparcial.entities.Space;
import com.uca.pncsegundoparcial.service.SpaceService;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/entities/Space")
@AllArgsConstructor
public class SpaceController {
    private final SpaceService spaceService;

    @GetMapping
    public ResponseEntity<GeneralResponse> findAll(){
        return ResponseEntity.ok(GeneralResponse.builder()
                .data(spaceService.findAllSpaces())
                .message("All spaces found")
                .build());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GeneralResponse> getSpaceById(@PathVariable int id) {
        return ResponseEntity.ok(GeneralResponse.builder()
                .data(spaceService.findSpaceById(id))
                .message("Space found with id: " + id)
                .build());
    }

    @PostMapping
    public ResponseEntity<GeneralResponse> createPokemon(@RequestBody SpaceDTORequest space) {
        spaceService.createSpace(space);
        return ResponseEntity.ok(GeneralResponse.builder()
                .data(space)
                .message("Space has been created")
                .build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<GeneralResponse> updateSpace(int id,@RequestBody Space space) {
        SpaceService.updateSpace(space);
        return ResponseEntity.ok(GeneralResponse.builder()
                .data(space)
                .message("Space has been updated")
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<GeneralResponse> deleteSpace(@PathVariable int id) {
        SpaceService.deleteSpaceById(id);
        return ResponseEntity.ok(GeneralResponse.builder()
                .data(SpaceService.findSpaceById(id))
                .message("Space has been deleted")
                .build());
    }





}
