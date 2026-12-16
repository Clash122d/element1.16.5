// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.minedi.annotation;

import java.lang.annotation.Inherited;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@BaseAnnotation
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE })
@Inherited
public @interface Component {
}
