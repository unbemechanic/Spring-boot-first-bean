import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App {
    public static void main(String[] args) {
        ApplicationContext applicationContext =
                new AnnotationConfigApplicationContext(AppConfig.class);
        HelloWorld tree =
                (HelloWorld) applicationContext.getBean("helloworld");
        HelloWorld leaf =
                (HelloWorld) applicationContext.getBean("helloworld");
        System.out.println("HelloWorld compare: " + (tree == leaf));

        Cat one = (Cat) applicationContext.getBean("cat");
        Cat two = (Cat) applicationContext.getBean("cat");
        System.out.println("Cat compare: " + (one == two));
        System.out.println(two.getMessage());

        System.out.println(tree);
        System.out.println(leaf);
        System.out.println(one);
        System.out.println(two);

    }
}