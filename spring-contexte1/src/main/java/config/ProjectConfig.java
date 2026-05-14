package config;

import beans.MyBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan(basePackages = {"services", "repositories"})
public class ProjectConfig {

//    @Bean("A")
//    public MyBean myBean1() {
//      MyBean b =  new MyBean ();
//      b.setText("Hello World");
//      return  b;
//    }
//
//    @Bean("B")
//    // @Primary
//    public MyBean myBean2() {
//        MyBean b =  new MyBean ();
//        b.setText("Bye World");
//        return  b;
//    }
}
