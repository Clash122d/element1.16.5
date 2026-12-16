// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.common.initializedfields.qual;

import org.checkerframework.framework.qual.QualifierArgument;
import java.lang.annotation.Repeatable;
import org.checkerframework.framework.qual.InheritedAnnotation;
import org.checkerframework.framework.qual.PostconditionAnnotation;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
@PostconditionAnnotation(qualifier = InitializedFields.class)
@InheritedAnnotation
@Repeatable(List.class)
public @interface EnsuresInitializedFields {
    String[] value() default { "this" };
    
    @QualifierArgument("value")
    String[] fields();
    
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    @Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
    @PostconditionAnnotation(qualifier = InitializedFields.class)
    @InheritedAnnotation
    public @interface List {
        EnsuresInitializedFields[] value();
    }
}
