package spring_boot_reactjs.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import spring_boot_reactjs.models.ProdutoModelo;
import spring_boot_reactjs.models.RespostaModelo;
import spring_boot_reactjs.repository.ProdutoRepository;

// 08 - Serviço para listar produtos
@Service
public class ProdutoService {
    @Autowired
    private ProdutoRepository produtoRepositorio;

    @Autowired
    private RespostaModelo respostaModelo;

    // Método para listar todos os produtos
    public Iterable<ProdutoModelo> listar(){
        return produtoRepositorio.findAll();
    }

    // Método para cadastrar - 10 - Serviço para cadastrar produtos
    public ResponseEntity<?> cadastrar(ProdutoModelo produtoModelo ){

        if(produtoModelo.getDescricao().equals("")){
            respostaModelo.setMensagem("Descrição da marca e obrigatorio!");
            return new ResponseEntity<RespostaModelo>(respostaModelo, HttpStatus.BAD_REQUEST);

        } else if(produtoModelo.getMarca().equals("")){
            respostaModelo.setMensagem("O nome da marca é obrigatorio!");
            return new ResponseEntity<RespostaModelo>(respostaModelo, HttpStatus.BAD_REQUEST);
        }

        return new ResponseEntity<ProdutoModelo>(produtoRepositorio.save(produtoModelo), HttpStatus.CREATED);
    }

    // Método para alterar produtos - 12 - Serviço para alterar produtos
        public ResponseEntity<?> alterar(ProdutoModelo produtoModelo ){

        if(produtoModelo.getDescricao().equals("")){
            respostaModelo.setMensagem("Descrição da marca e obrigatorio!");
            return new ResponseEntity<RespostaModelo>(respostaModelo, HttpStatus.BAD_REQUEST);

        } else if(produtoModelo.getMarca().equals("")){
            respostaModelo.setMensagem("O nome da marca é obrigatorio!");
            return new ResponseEntity<RespostaModelo>(respostaModelo, HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<ProdutoModelo>(produtoRepositorio.save(produtoModelo), HttpStatus.OK);
    }

    // Método para Remover produtos - 14 - Serviço para remover produtos
    public ResponseEntity<RespostaModelo>remover(long codigo){
        produtoRepositorio.deleteById(codigo);

        respostaModelo.setMensagem("Produto foi removido com sucesso!");
        return new ResponseEntity<RespostaModelo>(respostaModelo, HttpStatus.OK);

    }


}
