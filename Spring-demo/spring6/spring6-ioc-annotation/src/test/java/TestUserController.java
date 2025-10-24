import com.example.spring6.autowired.controller.UserController;
import com.example.spring6.config.SpringConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class TestUserController {
    public static void main(String[] args) {
        /*
 使用xml文件进行加载
        ApplicationContext applicationContext = new ClassPathXmlApplicationContext("beans.xml");
 使用注解类形式进行加载
*/
        ApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class);
        UserController  userController = context.getBean(UserController.class);
        userController.add();
    }
}
