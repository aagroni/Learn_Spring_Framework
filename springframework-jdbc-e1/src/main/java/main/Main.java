package main;

import config.ProjectConfig;
import model.Product;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import repositories.ProductRepository;

public class Main {
    static void main(String[] args) {

        try(var ctx = new AnnotationConfigApplicationContext(ProjectConfig.class)){

            ProductRepository productRepository = ctx.getBean(ProductRepository.class);

            Product p = new Product();
            p.setName("Iphone 10");
            p.setPrice(250);

            productRepository.addProduct(p);
            System.out.println(productRepository.getProducts());

        }
    }
}
