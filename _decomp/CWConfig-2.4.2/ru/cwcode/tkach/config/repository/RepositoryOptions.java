// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.config.repository;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface RepositoryOptions {
    String name() default "";
}
