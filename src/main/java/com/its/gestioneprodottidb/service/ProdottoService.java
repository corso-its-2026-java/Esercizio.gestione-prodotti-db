package com.its.gestioneprodottidb.service;

import com.its.gestioneprodottidb.entity.Prodotto;

import java.util.List;

public interface ProdottoService {
    List<Prodotto> getAll();

    Prodotto findById(Long id);

    Prodotto insertById(Prodotto prodotto);
}
