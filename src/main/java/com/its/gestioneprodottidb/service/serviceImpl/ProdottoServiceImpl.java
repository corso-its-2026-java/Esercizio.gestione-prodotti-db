package com.its.gestioneprodottidb.service.serviceImpl;

import com.its.gestioneprodottidb.entity.Prodotto;
import com.its.gestioneprodottidb.repository.ProdottoRepository;
import com.its.gestioneprodottidb.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdottoServiceImpl implements ProdottoService {
    private String msg;
    @Autowired
    private ProdottoRepository prodottoRepository;

    @Override
    public List<Prodotto> getAll() {
        return prodottoRepository.findAll();

    }

    @Override
    public Prodotto findById(Long id) {
        if (id == null) {
            System.out.println("ID vuoto o non inserito");
        }
        if (prodottoRepository.findById(id).isPresent()) {
            return prodottoRepository.findById(id).get();
        } else {
            System.out.println("Qui non c'è nessun prodotto" + id);

        }
        return null;
    }

    @Override
    public Prodotto insertById(Prodotto prodotto) {

        return prodottoRepository.save(prodotto);

    }
}
