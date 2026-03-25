package co.istadhour.a01m1springwebmvc.repository;

import co.istadhour.a01m1springwebmvc.domain.Order_Line;
import org.springframework.data.repository.CrudRepository;

public interface OrderLineRepository extends
        CrudRepository<Order_Line , String> {
}
