// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.errorprone.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.METHOD, ElementType.CONSTRUCTOR })
public @interface InlineMeValidationDisabled {
    String value();
}
