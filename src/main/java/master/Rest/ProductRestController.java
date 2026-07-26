package master.Rest;


import master.entity.Product;
import master.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/product")
public class ProductRestController {

    @Autowired
    private ProductService productService;


    @GetMapping
    public List<Product>  getList(){

        return  this.productService.findAll();
    }

    @PostMapping
    public ResponseEntity<Product> save(@RequestBody Product product){
         Product saved = productService.save(product);
         return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        Optional<Product> productUpd = productService.findById(id);

        if(!productUpd.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        productService.delete(id);

        return ResponseEntity.noContent().build();
    }


    @PutMapping("/edit/{id}")
    public ResponseEntity<Product> edit(@PathVariable Long id, @RequestBody Product product ){
        Optional<Product> productUpd = productService.findById(id);

        if(!productUpd.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        productUpd.get().setLibelle(product.getLibelle());
        productUpd.get().setPrix(product.getPrix());

        return ResponseEntity.ok(productService.save(productUpd.get()));
       // return ResponseEntity.status(HttpStatus.OK).body(productService.save(productUpd.get()));

    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getById(@PathVariable Long id){
        Optional<Product> product = productService.findById(id);

        if(!product.isPresent()){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return  ResponseEntity.status(200).body(product.get());
    }

}
