package com.uca.pncsegundoparcial.Repository;

import com.uca.pncsegundoparcial.entities.Space;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@SpaceRepository
public interface SpaceRepository {
    static boolean existsById(int id) {
        return false;
    }

    <space> List<space> findAll();

    void save(Space entity);

    void deleteById(int id);
}