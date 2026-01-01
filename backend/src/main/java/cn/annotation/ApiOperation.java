package cn.annotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
public @interface ApiOperation {
    String value();
    String summary() default "";
    String description() default "";
    String method() default "GET";
    String[] tags() default {};
    ApiParam[] parameters() default {};
    ApiResponse[] responses() default {};
}
