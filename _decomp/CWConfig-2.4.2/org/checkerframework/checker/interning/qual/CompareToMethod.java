// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.interning.qual;

import org.checkerframework.framework.qual.InheritedAnnotation;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.METHOD })
@Retention(RetentionPolicy.RUNTIME)
@InheritedAnnotation
public @interface CompareToMethod {
}
