package com.its.gestioneprodottidb.controller;

import com.its.gestioneprodottidb.entity.Prodotto;
import com.its.gestioneprodottidb.service.ProdottoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/prodotti")
public class ProdottoController {

    @Autowired
    private ProdottoService prodottoService;

    @GetMapping("/get-all")
    public List<Prodotto> getAll() {
        return prodottoService.getAll();

    }
    @GetMapping("/find/{id}")
    public Prodotto findById(@PathVariable Long id) {
        return prodottoService.findById(id);
    }
    @PostMapping("/insert")
       public Prodotto insertById(@RequestBody Prodotto prodotto) {
        return prodottoService.insertById(prodotto);
    }


}
