package co.istadhour.a01m1springwebmvc.service;

import co.istadhour.a01m1springwebmvc.Util.RandomUtil;
import co.istadhour.a01m1springwebmvc.controller.ProductResponse;
import co.istadhour.a01m1springwebmvc.domain.Category;
import co.istadhour.a01m1springwebmvc.domain.Product;
import co.istadhour.a01m1springwebmvc.dto.CreateProductRequest;
import co.istadhour.a01m1springwebmvc.repository.CategoryRepository;
import co.istadhour.a01m1springwebmvc.repository.ProductRepository;
import org.hibernate.query.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductServiceImpl implements ProductService {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public ProductServiceImpl(CategoryRepository categoryRepository,
                              ProductRepository productRepository) {
        this.categoryRepository = categoryRepository;
        this.productRepository = productRepository;
    }

    // ================= GET ALL =================
    @Override
    public Page getAll(int pageNumber, int pageSize) {

        Pageable pageable = PageRequest.of(pageNumber, pageSize);

        return productRepository.findAll(pageable)
                .map(product -> ProductResponse.builder()
                        .code(product.getCode())
                        .name(product.getName())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .picture(product.getPicture())
                        .isAvailable(product.getIsAvailable())
                        .build());
    }

    @Override
    public ProductResponse createNew(co.istadhour.a01m1springwebmvc.service.CreateProductRequest createProductRequest) {
        return null;
    }

    // ================= CREATE NEW =================
    @Override
    public ProductResponse createNew(CreateProductRequest createProductRequest) {

        // Validate Category ID
        Category category = categoryRepository
                .findById(createProductRequest.categoryId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Category ID not found"
                ));

        // Convert DTO → Entity
        Product product = new Product();
        product.setName(createProductRequest.name());
        product.setDescription(createProductRequest.description());
        product.setPrice(createProductRequest.price());
        product.setPicture(createProductRequest.picture());
        product.setCategory(category);

        // Auto fields
        product.setCode(RandomUtil.generateProductCode());
        product.setIsAvailable(true);

        // Save
        productRepository.save(product);

        // Convert Entity → Response
        return ProductResponse.builder()
                .code(product.getCode())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .picture(product.getPicture())
                .isAvailable(product.getIsAvailable())
                .build();
    }
}