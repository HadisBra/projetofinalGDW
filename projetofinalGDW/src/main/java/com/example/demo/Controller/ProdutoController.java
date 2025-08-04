package com.example.demo.Controller;

import com.example.demo.Model.Entity.Produto;
import com.example.demo.Model.Repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@Transactional
public class ProdutoController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping("/produto/cadastrar")
    public String mostrarFormulario(Model model) {
        model.addAttribute("produto", new Produto());
        return "cadastra-produto";
    }

    @PostMapping("/produto/cadastrar")
    public String cadastrarProduto(@ModelAttribute Produto produto) {
        produtoRepository.save(produto);
        return "redirect:/consulta";
    }


    @GetMapping("/produto/editar/{id}")
    public String editarProduto(@PathVariable Long id, Model model) {
        Produto produto = produtoRepository.findById(id);
        model.addAttribute("produto", produto);
        return "editar-produto";
    }

    @PostMapping("/produto/atualizar")
    public String atualizarProduto(@ModelAttribute Produto produto) {
        produtoRepository.update(produto);
        return "redirect:/consulta";
    }

    @GetMapping("/produto/deletar/{id}")
    public String deletarProduto(@PathVariable Long id) {
        produtoRepository.delete(id);
        return "redirect:/consulta";
    }


}


//    @PostMapping("/cadastra-produto")
//    @Transactional
//    public  String cadastraProduto(Produto produto){
//        if (produto.getId() == null) {
//            produtoRepository.save(produto);
//        } else {
//            Produto existingProduto = produtoRepository.findById(produto.getId());
//            if (existingProduto != null) {
//                existingProduto.setNome(produto.getNome());
//                existingProduto.setDescricao(produto.getDescricao());
//                existingProduto.setPreco(produto.getPreco());
//                existingProduto.setCategoria(produto.getCategoria());
//                existingProduto.setEstoque(produto.getEstoque());
//                produtoRepository.save(existingProduto);
//            }
//        }
//        return "redirect:/consulta";
//    }



