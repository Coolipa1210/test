package cn.annotation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({})
public @interface ApiParam {
    String name();
    String description() default "";
    boolean required() default false;
    String dataType() default "string";
    String example() default "";
}
