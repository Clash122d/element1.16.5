// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.calledmethods.qual;

import org.checkerframework.framework.qual.QualifierArgument;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.PostconditionAnnotation;

@PostconditionAnnotation(qualifier = CalledMethods.class)
@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
public @interface EnsuresCalledMethods {
    String[] value();
    
    @QualifierArgument("value")
    String[] methods();
}
