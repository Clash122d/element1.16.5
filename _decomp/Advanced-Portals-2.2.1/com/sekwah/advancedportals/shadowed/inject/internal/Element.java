// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.shadowed.inject.internal;

import com.sekwah.advancedportals.shadowed.inject.BindingAnnotation;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;

@Retention(RetentionPolicy.RUNTIME)
@BindingAnnotation
@interface Element {
    String setName();
    
    int uniqueId();
    
    Type type();
    
    String keyType();
    
    public enum Type
    {
        MAPBINDER, 
        MULTIBINDER;
    }
}
