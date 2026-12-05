package com.apiposto.apiposto.service;

import com.apiposto.apiposto.infrastructure.entities.BombasDeCombustivel;
import com.apiposto.apiposto.infrastructure.repositories.BombaDeCombustivelRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BombaDeCombustivelService {

    private final BombaDeCombustivelRepository bombaDeCombustivelRepository;

    // CRUD
    public void criar(BombasDeCombustivel bombaDeCombustivel){
        bombaDeCombustivelRepository.save(bombaDeCombustivel);
    }

    public List<BombasDeCombustivel> buscarBombasDeCombustivel(){
        return bombaDeCombustivelRepository.findAll();
    }

    public BombasDeCombustivel buscarBombaDeCombustivelPorId(Integer id){
        return bombaDeCombustivelRepository.findById(id).orElseThrow(() -> new NullPointerException("Bomba de combustivel não encontrada pelo id " + id));
    }

    @Transactional
    public void deletarBombaDeCombustivel(Integer id){
        bombaDeCombustivelRepository.deleteById(id);
    }

    public void alterarBombaDeCombustivel(Integer id, BombasDeCombustivel bombasDeCombustivel){
        BombasDeCombustivel bomba = buscarBombaDeCombustivelPorId(id);
        bombasDeCombustivel.setId(bomba.getId());
        bombaDeCombustivelRepository.save(bombasDeCombustivel);
    }


}
