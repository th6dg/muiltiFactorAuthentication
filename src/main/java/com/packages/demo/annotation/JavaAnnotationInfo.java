package com.packages.demo.annotation;

import java.lang.annotation.*;

@Repeatable(JavaAnnotations.class)
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface JavaAnnotationInfo {
    String name() default "";
    String action() default "";
}
