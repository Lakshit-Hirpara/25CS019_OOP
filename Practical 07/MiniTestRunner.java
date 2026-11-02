import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class MiniTestRunner {
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.METHOD)
    private @interface Run {}

    private static final class SampleTests {
        @Run
        public void additionTest() {
            if (2 + 2 != 4) {
                throw new AssertionError("Addition test failed");
            }
        }

        @Run
        public void stringTest() {
            if (!"oop".toUpperCase().equals("OOP")) {
                throw new AssertionError("String test failed");
            }
        }

        public void notATest() {
            throw new AssertionError("This method must not run");
        }
    }

    public static void main(String[] args) throws InvocationTargetException, IllegalAccessException {
        Object target = new SampleTests();
        int executed = 0;
        for (Method method : target.getClass().getDeclaredMethods()) {
            if (method.isAnnotationPresent(Run.class) && method.getParameterCount() == 0) {
                method.invoke(target);
                executed++;
                System.out.println(method.getName() + ": passed");
            }
        }
        System.out.println("Tests run: " + executed);
    }
}