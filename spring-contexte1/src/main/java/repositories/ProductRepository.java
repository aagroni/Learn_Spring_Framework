package repositories;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class ProductRepository {


    public void addProduct() {
        System.out.println("Product was Added");
    }
}
