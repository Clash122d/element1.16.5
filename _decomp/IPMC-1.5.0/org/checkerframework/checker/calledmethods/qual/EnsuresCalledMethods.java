// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.calledmethods.qual;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;
import org.checkerframework.framework.qual.QualifierArgument;
import org.checkerframework.framework.qual.InheritedAnnotation;
import java.lang.annotation.Repeatable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.PostconditionAnnotation;

@PostconditionAnnotation(qualifier = CalledMethods.class)
@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
@Repeatable(List.class)
@InheritedAnnotation
public @interface EnsuresCalledMethods {
    String[] value();
    
    @QualifierArgument("value")
    String[] methods();
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
    @InheritedAnnotation
    @PostconditionAnnotation(qualifier = CalledMethods.class)
    public @interface List {
        EnsuresCalledMethods[] value();
    }
}
