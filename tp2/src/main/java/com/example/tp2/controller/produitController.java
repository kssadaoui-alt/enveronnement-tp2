package com.example.tp2.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@RequestMapping("/produit")
public class produitController {

    private final List<Produit> produits = List.of(
            new Produit("laptop", 1200.000,14),
            new produit("laptop", 1200.000,14),
            new produit("laptop", 1200.000,14),
            new produit("laptop", 1200.000,14)
    );

    @GetMapping("/List")
    public String List(Model model){
        model.addAttribute("produits", produits);
        return "produit/list";
    }
}