package main;

import beans.Cat;
import beans.Owner;
import config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    static void main(String[] args) {


        try (var ctx = new AnnotationConfigApplicationContext(ProjectConfig.class)){
          //  Cat cat1 = ctx.getBean(Cat.class);
            Owner owner1 = ctx.getBean(Owner.class);
            //cat1.setName("Leo");
            //System.out.println(cat1);
            System.out.println(owner1);
        }
    }
}
