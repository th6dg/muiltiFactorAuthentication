package com.packages.demo.annotation;

import java.lang.annotation.*;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface ClassInfo {
    String nameClass() default "";
    String actionClass() default "";
}
