package master.repository;

import master.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface ProductRepository extends JpaRepository<Product, Long> {

      List<Product> findByPrixGreaterThan(double prix);
      List<Product> findByPrixGreaterThanAndLibelleContaining(double prix, String chaine);
}
