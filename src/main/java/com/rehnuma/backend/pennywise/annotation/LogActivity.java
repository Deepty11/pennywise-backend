package com.rehnuma.backend.pennywise.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD)     // can only be put on methods
@Retention(RetentionPolicy.RUNTIME) //spring can read it while the app runs
public @interface LogActivity {
}
