// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extension.platform.binding;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
public @interface Binding {
    String value() default "";
}
