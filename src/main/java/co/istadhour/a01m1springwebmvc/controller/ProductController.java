package co.istadhour.a01m1springwebmvc.controller;

import co.istadhour.a01m1springwebmvc.controller.ProductResponse;
import co.istadhour.a01m1springwebmvc.dto.CreateProductRequest;
import co.istadhour.a01m1springwebmvc.service.ProductService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@Slf4j
public class ProductController<CreateProductRequest, ProductReesponse, ProductDto, ProductResponse> {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PatchMapping("/{code}")
    public ProductReesponse patchByCode(
            @PathVariable String code,
            @Valid @RequestBody
            ProductDto productDto
    ) {
        log.info("patchByCode: {}, newData: {}",
                code,
                productDto);
        return null;
    }

    @PutMapping("/{code}")
    public <ProductResponse, UpdateProductRequest> ProductResponse updateByCode(
            @PathVariable String code,
            @RequestBody
            UpdateProductRequest updateProductRequest
    ) {
        log.info("updateByCode: {}, newData: {}",
                code,
                updateProductRequest);
        return null;
    }

    @DeleteMapping("/{code}")
    public <ProductResponse> ProductResponse deleteByCode(@PathVariable String code) {
        log.info("deleteByCode: {}", code);
        return null;
    }

    @ResponseStatus(HttpStatus.ACCEPTED)
    @PostMapping
    public <ProductResponse> ProductResponse createNew(
            @RequestBody
            CreateProductRequest createProductRequest
    ) {
        log.info("createNew: {}", createProductRequest);
        return (ProductResponse) productService.createNew((co.istadhour.a01m1springwebmvc.dto.CreateProductRequest) createProductRequest);
    }

    @GetMapping("/{code}")
    public ProductResponse getByCode(@PathVariable String code) {
        log.info("getByCode: {}", code);
        return null;
    }

    @GetMapping
    public List<ProductResponse> getAll(
            @RequestParam(required = false, defaultValue = "0") int pageNum,
            @RequestParam(required = false, defaultValue = "20") int pageSize
    ) {
        log.info("getAll with pageNumber: {} and pageSize: {}", pageNum, pageSize);
        return List.of();
    }

}
