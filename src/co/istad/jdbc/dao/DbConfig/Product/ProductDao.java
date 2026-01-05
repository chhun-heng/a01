package co.istad.jdbc.dao.DbConfig.Product;

import co.istad.jdbc.model.Product;
import java.util.List;

public interface ProductDao {
    List<Product> findAll();
}
