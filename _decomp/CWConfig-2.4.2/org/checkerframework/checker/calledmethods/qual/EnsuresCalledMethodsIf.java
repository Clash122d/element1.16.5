// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.calledmethods.qual;

import org.checkerframework.framework.qual.QualifierArgument;
import java.lang.annotation.Repeatable;
import org.checkerframework.framework.qual.InheritedAnnotation;
import org.checkerframework.framework.qual.ConditionalPostconditionAnnotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
@ConditionalPostconditionAnnotation(qualifier = CalledMethods.class)
@InheritedAnnotation
@Repeatable(List.class)
public @interface EnsuresCalledMethodsIf {
    String[] expression();
    
    boolean result();
    
    @QualifierArgument("value")
    String[] methods();
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
    @ConditionalPostconditionAnnotation(qualifier = CalledMethods.class)
    @InheritedAnnotation
    public @interface List {
        EnsuresCalledMethodsIf[] value();
    }
}
