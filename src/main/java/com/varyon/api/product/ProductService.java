package com.varyon.api.product;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository repository;

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public List<Product> search(String query) {
        if (query == null || query.isBlank()) return findAll();
        return repository.search(query.trim());
    }

    @Transactional
    public Product create(Product product) {
        return repository.save(product);
    }

    @Transactional
    public Product update(Long id, Product updated) {
        Product existing = findById(id);
        existing.setName(updated.getName());
        existing.setStore(updated.getStore());
        existing.setStoreLabel(updated.getStoreLabel());
        existing.setLink(updated.getLink());
        existing.setImage(updated.getImage());
        existing.setAlt(updated.getAlt());
        existing.setDescription(updated.getDescription());
        existing.setYoutubeIds(updated.getYoutubeIds());
        existing.setTags(updated.getTags());
        existing.setCategory(updated.getCategory());
        return repository.save(existing);
    }

    public List<String> findCategories() {
        return repository.findDistinctCategories();
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) throw new ProductNotFoundException(id);
        repository.deleteById(id);
    }
}
