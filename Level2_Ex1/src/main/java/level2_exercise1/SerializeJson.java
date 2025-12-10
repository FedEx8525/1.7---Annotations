package level2_exercise1;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface SerializeJson {
    String directory ();
    String fileName() default "";
}
