// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.common.cwcode.config;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import ru.cwcode.tkach.minedi.annotation.Component;

@Component
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
public @interface Config {
    String path() default "";
}
