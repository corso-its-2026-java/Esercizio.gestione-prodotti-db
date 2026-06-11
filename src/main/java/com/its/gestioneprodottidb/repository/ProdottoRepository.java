package com.its.gestioneprodottidb.repository;

import com.its.gestioneprodottidb.entity.Prodotto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface ProdottoRepository extends JpaRepository<Prodotto,Long> {
}
