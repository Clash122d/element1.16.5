// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.dev.misfitlabs.kotlinguice4.multibindings;

import ru.elementcraft.commons.__libraries__.com.google.inject.BindingAnnotation;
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
        MULTIBINDER, 
        OPTIONALBINDER;
    }
}
