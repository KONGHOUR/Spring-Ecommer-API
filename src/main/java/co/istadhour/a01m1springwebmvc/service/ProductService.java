package co.istadhour.a01m1springwebmvc.service;

import co.istadhour.a01m1springwebmvc.controller.ProductResponse;
import co.istadhour.a01m1springwebmvc.dto.CreateProductRequest;
import org.hibernate.query.Page;

public interface ProductService<ProductResponse> {

    Page<CreateProductResponse> getAll(int pageNumber, int pageSize);

    ProductResponse createNew(co.istadhour.a01m1springwebmvc.service.CreateProductRequest createProductRequest);

    //Define your logic here...
    ProductResponse createNew(CreateProductRequest createProductRequest);

}
