// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.calledmethods.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
public @interface EnsuresCalledMethodsVarArgs {
    String[] value();
}
