package spring_boot_reactjs.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import spring_boot_reactjs.models.ProdutoModelo;
import spring_boot_reactjs.models.RespostaModelo;
import spring_boot_reactjs.service.ProdutoService;

// 09 - Rota para listar produtos
@RestController
@CrossOrigin(origins = "*") // 16 - CORS
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    // Rota para deletar produtos - 15 - Rota para remover produtos
    @DeleteMapping("/remover{codigo}")
    public ResponseEntity<RespostaModelo> remover(@PathVariable long codigo){
        return produtoService.remover(codigo);
    }

    // Rota para alterar produtos - 13 - Rota para alterar produtos
    @GetMapping("/alterar")
    public ResponseEntity<?> alterar(@RequestBody ProdutoModelo produtoModelo){
        return produtoService.alterar(produtoModelo);
    }
    
    // Rota para Cadastrar produtos - 11 - Rota para cadastrar produtos
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody ProdutoModelo produtoModelo){
        return produtoService.cadastrar(produtoModelo);
    }
    
    // Rota para listar produtos
    @GetMapping("/listar")
    public Iterable<ProdutoModelo> listar(){
        return produtoService.listar();
    }

    // Rota raiz
    @GetMapping("/")
    public String rota(){
        return "Api funcionando!";
    }

}
