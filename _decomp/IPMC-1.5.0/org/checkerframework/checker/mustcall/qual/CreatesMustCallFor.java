// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.mustcall.qual;

import java.lang.annotation.Documented;
import org.checkerframework.framework.qual.JavaExpression;
import java.lang.annotation.Repeatable;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.InheritedAnnotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD })
@InheritedAnnotation
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(List.class)
public @interface CreatesMustCallFor {
    @JavaExpression
    String value() default "this";
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.METHOD })
    @InheritedAnnotation
    public @interface List {
        CreatesMustCallFor[] value();
    }
}
