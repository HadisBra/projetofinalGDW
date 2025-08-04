// ConsultaController.java
package com.example.demo.Controller;

import com.example.demo.Model.Repository.ClienteRepository;
import com.example.demo.Model.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ConsultaController {

    @Autowired
    ClienteRepository clienteRepository;
    @Autowired
    ProdutoRepository produtoRepository;

    // Método para exibir a página de consulta
    @GetMapping("/consulta")
    public String consulta(Model model) {
        model.addAttribute("produtos", produtoRepository.findAll());
        model.addAttribute("clientes", clienteRepository.findAll());
        return "consulta";
    }

}