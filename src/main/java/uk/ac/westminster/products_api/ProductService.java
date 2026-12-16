package uk.ac.westminster.products_api;

import org.springframework.stereotype.Service;
import uk.ac.westminster.products_api.exception.ProductNotFoundException;
import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public Product addProduct(Product product) {
        product.setId(null); // the repository chooses the id, so nothing is overwritten
        return productRepository.save(product);
    }

    public void deleteProduct(Long id) {
        getProductById(id); // throws if the product does not exist
        productRepository.delete(id);
    }

    public List<Product> findByName(String name) {
        String wanted = name.toLowerCase();
        return productRepository.findAll().stream()
                .filter(p -> p.getName() != null && p.getName().toLowerCase().contains(wanted))
                .toList();
    }

    public List<String> getAllSummaries() {
        return productRepository.findAll().stream()
                .map(Product::getSummary)
                .toList();
    }
}
