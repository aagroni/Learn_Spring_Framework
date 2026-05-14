package main;

import beans.MyBean;
import config.ProjectConfig;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import services.ProductDeliveryService;

public class Main {

    /*
    *
    * XML
    * Annotations
    *
    *
    * */
    static void main(String[] args) {

//        try (var context = new AnnotationConfigApplicationContext(ProjectConfig.class)) {
//
//                //By Type
//               MyBean b1 =  context.getBean(MyBean.class);
//               MyBean b2 =  context.getBean(MyBean.class);
//               MyBean b3 =  context.getBean(MyBean.class);
//
////               //By Type
////               MyBean b1 =  context.getBean("A",MyBean.class);
////               MyBean b2 =  context.getBean("B", MyBean.class);
////               MyBean b3 =  context.getBean("A",MyBean.class);
//
//            System.out.println(b1.getText());
//            System.out.println(b2.getText());
//            System.out.println(b3.getText());
//        }

        try (var context = new AnnotationConfigApplicationContext(ProjectConfig.class)){
            ProductDeliveryService service =  context.getBean(ProductDeliveryService.class);
            service.addSomeProducts();
            System.out.println(service);
        }

        //Creating an Instance out of Context (Spring doesn't manage this, void init() it's not used)
//        MyBean b = new MyBean();
//        System.out.println(b.getText());

    }
}
