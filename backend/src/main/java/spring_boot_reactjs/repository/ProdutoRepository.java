package spring_boot_reactjs.repository;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import spring_boot_reactjs.models.ProdutoModelo;

@Repository
public interface ProdutoRepository extends CrudRepository<ProdutoModelo, Long>{

}
