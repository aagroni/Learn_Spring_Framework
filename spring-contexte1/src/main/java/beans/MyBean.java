package beans;

import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;



@Component
public class MyBean {

    private String text;

    @PostConstruct
    private void init(){
        this.setText("From the Bean Itself");
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    @Override
    public String toString() {
        return "MyBean{" +
                "text='" + text + '\'' +
                '}';
    }

    //Whatever you want
}
