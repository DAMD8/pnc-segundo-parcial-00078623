package com.uca.pncsegundoparcial.service;

import com.uca.pncsegundoparcial.Repository.SpaceRepository;
import com.uca.pncsegundoparcial.dto.request.SpaceDTORequest;
import com.uca.pncsegundoparcial.dto.response.SpaceDTOResponse;
import com.uca.pncsegundoparcial.entities.Space;
import com.uca.pncsegundoparcial.utils.SpaceMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

import java.util.List;

@Service
@AllArgsConstructor
public class SpaceService {

    private SpaceRepository spaceRepository;

    public static void deleteSpaceById(int id) {
    }

    public void createSpace(SpaceDTORequest space){
        spaceRepository.save(SpaceMapper.toEntity(space));
    }

    public <space> List<space> findAllSpaces(){
        return spaceRepository.findAll();
    }

    public SpaceDTOResponse findSpaceById(int id){
        return SpaceMapper.toResponse(spaceRepository.findById(id).get());
    }

    public void spacePokemonById(int id){
        spaceRepository.deleteById(id);
    }

    public void updateSpace(int id, SpaceDTORequest space){
        Space spaceToUpdate = SpaceMapper.toEntity(space);
        if (SpaceRepository.existsById(id)){
            spaceToUpdate.setId(id);
        }
        spaceRepository.save(spaceToUpdate);
    }
}
