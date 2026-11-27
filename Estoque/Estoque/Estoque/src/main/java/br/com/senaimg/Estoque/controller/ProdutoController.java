package br.com.senaimg.Estoque.controller;

import br.com.senaimg.Estoque.model.Produto;
import br.com.senaimg.Estoque.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProdutoController {
    @Autowired
    private ProdutoRepository repository;


    @GetMapping("/")
    public String listarProdutos(@RequestParam(required = false) String busca, Model model) {
        List<Produto> todos = repository.findAll();

        
        List<Produto> produtos = (busca != null && !busca.isEmpty())
                ? repository.findByNomeContainingIgnoreCase(busca.trim())
                : todos;


        double totalGeral = todos.stream().mapToDouble(Produto::calcularValorEstoque).sum();

        model.addAttribute("produtos", produtos);
        model.addAttribute("busca", busca);
        model.addAttribute("totalGeral", totalGeral);
        model.addAttribute("novoProduto", new Produto());
        return "index";
    }


    @PostMapping("/salvar")
    public String salvarProduto(@ModelAttribute Produto produto) {
        repository.save(produto);
        return "redirect:/";
    }


    @GetMapping("/adicionar/{id}")
    public String adicionarUnidade(@PathVariable Long id) {
        Produto p = repository.findById(id).orElse(null);
        if (p != null) {
            p.adicionarEstoque(1);
            repository.save(p);
        }
        return "redirect:/";
    }


    @GetMapping("/remover/{id}")
    public String removerUnidade(@PathVariable Long id) {
        Produto p = repository.findById(id).orElse(null);
        if (p != null) {
            p.removerEstoque(1);
            repository.save(p);
        }
        return "redirect:/";
    }
    @GetMapping("/excluir/{id}")
    public String excluirProduto(@PathVariable Long id) {
        repository.deleteById(id);
        return "redirect:/";
    }
}
