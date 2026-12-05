package co.istad.testapigen14;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public void selectAllProducts() {
        log.info("Select all products");
    }
// @ResponseStatus(HttpStatus.CREATED)
@PostMapping
public ResponseEntity<?> createNewProduct(
        @RequestBody ProductRequest productRequest
) {
    log.info("Create new product with data: {}", productRequest);
    if (productRequest.price() > 10000) {
        return new ResponseEntity<>("Price cannot be greater than 10000", HttpStatus.INTERNAL_SERVER_ERROR);
    } else if (productRequest.price() < 0) {
        return new ResponseEntity<>("Price cannot be less than 0", HttpStatus.BAD_REQUEST);
    } else {
        return new ResponseEntity<>("New product created successfully", HttpStatus.CREATED);
    }
}
    @PutMapping("/{id}")
    public void putProductById(@PathVariable Integer id) {
        log.info("Update product by id: {}", id);
    }
    @PatchMapping("/{id}")
    public void patchProductById(@PathVariable Integer id) {
        log.info("Update partially product by id: {}", id);
    }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProductById(@PathVariable Integer id) {
        log.info("Delete product by id: {}", id);
    }
}
