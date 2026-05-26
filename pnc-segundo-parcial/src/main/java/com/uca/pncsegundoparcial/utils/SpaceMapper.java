package com.uca.pncsegundoparcial.utils;

import com.uca.pncsegundoparcial.entities.Space;

public class SpaceMapper {
    public static Space toEntity(SpaceDTORequest pokemonDTORequest){
        return Pokemon.builder()
                .name(pokemonDTORequest.full_name())
                .level(pokemonDTORequest.level())
                .type(pokemonDTORequest.type())
                .weakness(pokemonDTORequest.weakness())
                .build();
    }

    public static PokemonDTOResponse toResponse(Pokemon pokemon){
        return new PokemonDTOResponse(
                pokemon.getName(),
                pokemon.getLevel()
        );
}
